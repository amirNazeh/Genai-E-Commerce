package net.genai.ecommerce.controller;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import net.genai.ecommerce.dto.CartItemDto;
import net.genai.ecommerce.model.CartItem;
import net.genai.ecommerce.response.CartItemSizeResponse;
import net.genai.ecommerce.response.OkResponse;
import net.genai.ecommerce.service.CartItemService;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/ecommerce")
@CrossOrigin(origins = { "http://localhost:4200/", "http://localhost:4300/", "http://dashboard.genai-test.site", 
"http://genai-test.site" })
public class CartItemController {
    @Autowired
    public CartItemService cartItemService;

    @PostMapping("/addproducttocartitem")
    public ResponseEntity<?> addProductToCart(@RequestBody CartItemDto cartItemDto) {

        cartItemService.addProductToCart(cartItemDto);
        return ResponseEntity.ok(new OkResponse("add Product to cart"));
    }

    @PostMapping("/removeproduct")
    public ResponseEntity<?> removeProductFromCart(@RequestBody CartItemDto cartItemDto) {
        cartItemService.removeProductFromCart(cartItemDto);
        return ResponseEntity.ok(new OkResponse("Product removed successfully"));
    }

    @PostMapping("/updateQuantity")
    public ResponseEntity<?> updateQuantity(@RequestBody CartItemDto cartItemDto) {
        CartItem updatedCartItem = cartItemService.updateCart(cartItemDto);
        return ResponseEntity.ok(updatedCartItem);
    }

    @GetMapping("/getcartitemsize/{userId}")
    public ResponseEntity<?> getCartItemSize(@PathVariable UUID userId) {
        CartItemSizeResponse cart = cartItemService.getCartItemSize(userId);
        return ResponseEntity.ok(cart);
    }

    @GetMapping("/getproductsfromcartitem/{userId}")
    public ResponseEntity<?> getCartItemsByUser(@PathVariable UUID userId) {
        CartItem cart = cartItemService.getCartItemsByUser(userId);
        return ResponseEntity.ok(cart);
    }
}
