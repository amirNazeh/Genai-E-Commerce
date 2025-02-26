package net.genai.ecommerce.service;

import java.util.Iterator;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import net.genai.ecommerce.Exception.CannotUpdateSkuException;
import net.genai.ecommerce.model.Product;
import net.genai.ecommerce.model.ProductColor;
import net.genai.ecommerce.model.Size;
import net.genai.ecommerce.repository.ProductColorRepository;

@Service
public class ProductColorService {

	@Autowired
	private ProductColorRepository productVariantRepository;

	// @Transactional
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
		existingVariant.setName(updatedVariant.getName());
		// existingVariant.setPrice(updatedVariant.getPrice());
		// existingVariant.setStock(updatedVariant.getStock());
		// existingVariant.setSku(updatedVariant.getSku());
		// Update sizes without creating new objects
		existingVariant.setColor(updatedVariant.getColor());
		existingVariant.setIsMain(updatedVariant.getIsMain());
		existingVariant.setDescription(updatedVariant.getDescription());
		// existingVariant.setImages(updatedVariant.getImages());
		existingVariant.setPromotions(updatedVariant.getPromotions());
		List<Size> existingSizes = existingVariant.getSizes();
		List<Size> updatedSizes = updatedVariant.getSizes();

		if (updatedSizes != null) {
			for (Size updatedSize : updatedSizes) {
				Optional<Size> existingSizeOpt = existingSizes.stream()
						.filter(existingSize -> existingSize.getSku().equals(updatedSize.getSku()))
						.findFirst();

				if (existingSizeOpt.isPresent()) {
					Size existingSize = existingSizeOpt.get();
					System.out.println("existingSize" + existingSize);
					existingSize.setSize(updatedSize.getSize());
					existingSize.setStock(updatedSize.getStock());
					existingSize.setPrice(updatedSize.getPrice());
					existingSize.setPromotions(updatedSize.getPromotions());
				} else {
					throw new CannotUpdateSkuException();
				}
			}
		}
	}

}
