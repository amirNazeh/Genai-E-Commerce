package net.genai.ecommerce.service;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import net.genai.ecommerce.Exception.CategoryNotFoundException;
import net.genai.ecommerce.Exception.InvalidTimeRangeException;
import net.genai.ecommerce.Exception.ProductNotFoundException;
import net.genai.ecommerce.Exception.SkuDuplicationException;
import net.genai.ecommerce.Exception.TagNotFoundException;
import net.genai.ecommerce.model.Category;
import net.genai.ecommerce.model.Image;
import net.genai.ecommerce.model.Product;
import net.genai.ecommerce.model.ProductColor;
import net.genai.ecommerce.model.Promotion;
import net.genai.ecommerce.model.Size;
import net.genai.ecommerce.model.Tag;
import net.genai.ecommerce.repository.CategoryRepository;
import net.genai.ecommerce.repository.ProductRepository;
import net.genai.ecommerce.repository.SizeRepository;
import net.genai.ecommerce.repository.TagRepository;

@Service
public class ProductService {

	private String uploadDirectory = "images";

	@Autowired
	private ProductRepository productRepository;
	@Autowired
	private CategoryRepository categoryRepository;
	@Autowired
	private TagRepository tagRepository;
	@Autowired
	private SizeRepository sizeRepository;

	@Autowired
	private ProductColorService productVariantService;

	public Product saveProduct(Product product) {
		Set<Category> categorySet = new HashSet<>();
		Set<Tag> tagSet = new HashSet<>();
		for (Category category : product.getCategories()) {
			Category filterCategory = categoryRepository.findByName(category.getName())
					.orElseThrow(() -> new CategoryNotFoundException(category.getCategoryId()));
			categorySet.add(filterCategory);
		}
		for (Tag tag : product.getTags()) {
			Tag filterTag = tagRepository.findByName(tag.getName())
					.orElseThrow(() -> new TagNotFoundException(tag.getTagId()));
			tagSet.add(filterTag);
		}
		boolean isNewProduct = product.getProductId() == null;
		for (ProductColor color : product.getProductColors()) {
			for (Size size : color.getSizes()) {
				if (isNewProduct) {
					if (sizeRepository.existsBySku(size.getSku())) {
						throw new SkuDuplicationException();
					}
				} else {
					Optional<Size> existingSize = sizeRepository.findBySku(size.getSku());
					if (existingSize.isPresent() && !existingSize.get().getSizeId().equals(size.getSizeId())) {
						throw new SkuDuplicationException();
					}
				}
			}
			if (color.getPromotions() != null) {
				for (Promotion promotion : color.getPromotions()) {
					if (promotion.getEndDate().isBefore(promotion.getStartDate())) {
						throw new InvalidTimeRangeException();
					}
				}
			}
		}

		product.setReviews(new ArrayList<>());

		product.setCreatedAt(LocalDateTime.now());
		product.setUpdatedAt(LocalDateTime.now());
		product.setTags(tagSet);
		product.setCategories(categorySet);
		return productRepository.save(product);
	}

	public List<Product> getProductsByCategory(UUID categoryId) {
		return productRepository.findAllByCategories_CategoryId(categoryId);
	}

	public List<Product> getProducts() {
		List<Product> products = productRepository.findAll();
		return products;
	}

	public Optional<Product> getOneProduct(UUID id) {
		Optional<Product> optionalproduct = productRepository.findById(id);
		if (optionalproduct.isEmpty()) {
			return optionalproduct;
		}
		return optionalproduct;
	}

	public Product updateProduct(Product newProduct) {
		Set<Category> categorySet = new HashSet<>();
		Set<Tag> tagSet = new HashSet<>();
		Optional<Product> optionalproduct = productRepository.findById(newProduct.getProductId());
		if (optionalproduct.isEmpty()) {
			throw new ProductNotFoundException("Product with ID  " + newProduct.getProductId() + " not found.");
		}
		Product product = optionalproduct.get();
		if (newProduct.getName() != null) {
			product.setName(newProduct.getName());
		}
		if (newProduct.getDescription() != null) {
			product.setDescription(newProduct.getDescription());
		}
		if (newProduct.getWeight() > 0) {
			product.setWeight(newProduct.getWeight());
		}
		if (newProduct.getSizeType() != null) {
			product.setSizeType(newProduct.getSizeType());
		}
		if (newProduct.getDimensions() != null) {
			product.setDimensions(newProduct.getDimensions());
		}

		if (newProduct.getCategories() != null) {
			// Category filterCategory = new Category();
			for (Category category : newProduct.getCategories()) {
				Category filterCategory = categoryRepository.findByName(category.getName())
						.orElseThrow(() -> new IllegalArgumentException("Category not found"));
				categorySet.add(filterCategory);
			}
			product.setCategories(categorySet);
		}
		if (newProduct.getTags() != null) {
			for (Tag tag : newProduct.getTags()) {
				Tag filterTag = tagRepository.findByName(tag.getName())
						.orElseThrow(() -> new IllegalArgumentException("tag not found"));
				tagSet.add(filterTag);
			}
			product.setTags(tagSet);
		}

		if (newProduct.getSelectedSizes() != null) {
			product.getSelectedSizes().clear();
			product.getSelectedSizes().addAll(newProduct.getSelectedSizes());
		}

		if (newProduct.getShippings() != null) {
			product.getShippings().clear();
			product.getShippings().addAll(newProduct.getShippings());
		}

		product.setUpdatedAt(LocalDateTime.now());

		productVariantService.updateProductVariants(product, newProduct.getProductColors());
		productRepository.save(product);

		return product;
	}

	public void storeImages(Product savedProduct, MultipartFile[] images) {

		Map<String, ProductColor> colorMap = new HashMap<>();
		for (ProductColor color : savedProduct.getProductColors()) {
			colorMap.put(color.getColor(), color);
		}

		for (MultipartFile imageFile : images) {
			if (imageFile.getOriginalFilename() != null) {
				String[] parts = imageFile.getOriginalFilename().split("_", 2);
				String colorName = parts[0];

				ProductColor matchingColor = colorMap.get(colorName);

				if (matchingColor != null) {
					try {
						String filePath = saveFileToDirectory(imageFile, savedProduct.getProductId().toString(),
								parts[0], parts[1]);
						Image image = new Image();
						image.setFileName(parts[1]);
						image.setImageUrl(filePath);
						matchingColor.getImages().add(image);

					} catch (IOException e) {
						e.printStackTrace();
					}
				} else {
					System.err.println("No matching color found for: " + colorName);
				}
			}
		}

		saveProduct(savedProduct);
	}

	public Optional<Product> deleteProduct(UUID id) {
		Optional<Product> optionalProduct = productRepository.findById(id);

		if (optionalProduct.isPresent()) {
			// First, delete images associated with this product
			deleteProductImages(id);

			// Then, remove the product from the database
			productRepository.deleteById(id);

			return optionalProduct;
		}

		return Optional.empty();
	}

	private String saveFileToDirectory(MultipartFile file, String productFolder, String variantfolder, String fileName)
			throws IOException {
		String fileAbsolutePath = uploadDirectory + "/" + productFolder + "/" + variantfolder;
		File directory = new File(fileAbsolutePath);

		if (!directory.exists()) {
			if (!directory.mkdirs()) {
				throw new IOException("Failed to create directory " + fileAbsolutePath);
			}
		}

		String folderFileName = uploadDirectory + "/" + productFolder + "/" + variantfolder + "/" + fileName;
		File targetFile = new File(directory.getAbsolutePath() + "/" + fileName);

		if (!targetFile.exists()) {
			if (!targetFile.createNewFile()) {
				throw new IOException("Failed to create file " + folderFileName);
			}
		}

		file.transferTo(targetFile);
		return folderFileName;
	}

	private void deleteProductImages(UUID productId) {
		String productFolderPath = uploadDirectory + "/" + productId.toString();
		File productFolder = new File(productFolderPath);

		if (productFolder.exists()) {
			try {
				deleteDirectoryRecursively(productFolder);
				System.out.println("Deleted product images for product ID: " + productId);
			} catch (IOException e) {
				System.err.println("Failed to delete product images for product ID: " + productId);
				e.printStackTrace();
			}
		} else {
			System.out.println("No images found for product ID: " + productId);
		}
	}

	// Helper method to delete a folder and its contents
	private void deleteDirectoryRecursively(File file) throws IOException {
		if (file.isDirectory()) {
			for (File subFile : file.listFiles()) {
				deleteDirectoryRecursively(subFile);
			}
		}
		Files.deleteIfExists(file.toPath());
	}

}
