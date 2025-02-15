package net.genai.ecommerce.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jakarta.persistence.EntityNotFoundException;
import net.genai.ecommerce.dto.CartItemDto;
import net.genai.ecommerce.model.CartItem;
import net.genai.ecommerce.model.ProductColor;
import net.genai.ecommerce.model.User;
import net.genai.ecommerce.repository.CartItemRepository;
import net.genai.ecommerce.repository.ProductColorRepository;
import net.genai.ecommerce.repository.UserRepository;
import net.genai.ecommerce.response.CartItemSizeResponse;

@Service
public class CartItemService {
	@Autowired
	private CartItemRepository cartItemRepository;
	@Autowired
	private ProductColorRepository productVariantRepository;

	@Autowired
	private UserRepository userRepository;

	public void addProductToCart(CartItemDto cartItemDto) {
		User user = userRepository.findById(cartItemDto.getUserId())
				.orElseThrow(() -> new EntityNotFoundException("User not found"));
		List<ProductColor> productVariants = new ArrayList<>();
		for (UUID productVariantId : cartItemDto.getProductVariants()) {
			ProductColor productVariant = productVariantRepository.findById(productVariantId)
					.orElseThrow(() -> new EntityNotFoundException("ProductVariant not found"));
			productVariants.add(productVariant);
		}
		CartItem cart = cartItemRepository.findByUser(user);
		if (cart == null) {
			cart = new CartItem();
			cart.setUser(user);
			cart.setQuantity(1);
			cart.setProductVariants(new ArrayList<>());
		}
		cart.getProductVariants().addAll(productVariants);
		cartItemRepository.save(cart);
	}

	public void removeProductFromCart(CartItemDto cartItemDto) {
		User user = userRepository.findById(cartItemDto.getUserId())
				.orElseThrow(() -> new EntityNotFoundException("User not found"));
		List<ProductColor> productVariants = new ArrayList<>();
		for (UUID productVariantId : cartItemDto.getProductVariants()) {
			ProductColor productVariant = productVariantRepository.findById(productVariantId)
					.orElseThrow(() -> new EntityNotFoundException("ProductVariant not found"));
			productVariants.add(productVariant);
		}
		CartItem cart = cartItemRepository.findByUser(user);
		if (cart == null) {
			throw new EntityNotFoundException("Cart not found for user");
		}
		cart.getProductVariants().removeAll(productVariants);
		cartItemRepository.save(cart);
	}

	public CartItem updateCart(CartItemDto cartItemDto) {
		Optional<CartItem> cartItemOptional = cartItemRepository.findById(cartItemDto.getUserId());
		if (cartItemOptional.isEmpty()) {
			throw new EntityNotFoundException("CartItem not found");
		}

		CartItem cartItem = cartItemOptional.get();
		if (cartItem.getQuantity() == 0) {
			cartItemRepository.delete(cartItem);
			return null;
		}
		if (cartItem.getQuantity() <= 0) {
			throw new IllegalArgumentException("Quantity must be greater than 0");
		}
		cartItem.setQuantity(cartItem.getQuantity());
		return cartItemRepository.save(cartItem);
	}

	public CartItemSizeResponse getCartItemSize(UUID userId) {
		User user = userRepository.findById(userId).orElseThrow(() -> new EntityNotFoundException("User not found"));
		CartItem cart = cartItemRepository.findByUser(user);
		int sizeCart = cart.getProductVariants().size();
		return new CartItemSizeResponse(cart.getCartItemId(), cart.getUser().getUserId(), sizeCart);

	}

	public CartItem getCartItemsByUser(UUID userId) {
		User user = userRepository.findById(userId).orElseThrow(() -> new EntityNotFoundException("User not found"));

		CartItem cart = cartItemRepository.findByUser(user);
		return cart;
	}
}
