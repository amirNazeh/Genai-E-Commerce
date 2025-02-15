package net.genai.ecommerce.service;

import java.util.Iterator;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import net.genai.ecommerce.model.Product;
import net.genai.ecommerce.model.ProductColor;
import net.genai.ecommerce.repository.ProductColorRepository;

@Service
public class ProductColorService {

	@Autowired
	private ProductColorRepository productVariantRepository;

	@Transactional
	public void updateProductVariants(Product product, List<ProductColor> updatedVariants) {

		// Manage existing variants
		for (Iterator<ProductColor> iterator = product.getProductColors().iterator(); iterator.hasNext();) {
			ProductColor existingVariant = iterator.next();
			Optional<ProductColor> updatedVariant = updatedVariants.stream()
					.filter(v -> v.getColorId().equals(existingVariant.getColorId())).findFirst();

			if (updatedVariant.isPresent()) {
				// Update existing variant fields
				updateVariantDetails(existingVariant, updatedVariant.get());
			} else {
				// Remove variant if it's no longer included
				iterator.remove();
				productVariantRepository.delete(existingVariant); // Assuming you have a variant repository
			}
		}

		// Add new variants
		updatedVariants.stream().filter(v -> v.getColorId() == null).forEach(v -> product.getProductColors().add(v));
	}

	private void updateVariantDetails(ProductColor existingVariant, ProductColor updatedVariant) {
		// existingVariant.setName(updatedVariant.getName());
		// existingVariant.setPrice(updatedVariant.getPrice());
		// existingVariant.setStock(updatedVariant.getStock());
		// existingVariant.setSku(updatedVariant.getSku());
		existingVariant.setColor(updatedVariant.getColor());
		existingVariant.setIsMain(updatedVariant.getIsMain());
		// existingVariant.setDescription(updatedVariant.getDescription());
		// existingVariant.setImages(updatedVariant.getImages());
		// existingVariant.setPromotions(updatedVariant.getPromotions());
	}

}
