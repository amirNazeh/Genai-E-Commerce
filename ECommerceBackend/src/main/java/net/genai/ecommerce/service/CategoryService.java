package net.genai.ecommerce.service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import net.genai.ecommerce.Exception.CategoryDeletionException;
import net.genai.ecommerce.Exception.CategoryDuplicationException;
import net.genai.ecommerce.Exception.CategoryNotFoundException;
import net.genai.ecommerce.model.Category;
import net.genai.ecommerce.repository.CategoryRepository;
import net.genai.ecommerce.repository.ProductRepository;

@Service
public class CategoryService {
	@Autowired
	private ProductRepository productRepository;
	@Autowired
	private CategoryRepository categoryRepository;
	private static final String UPLOAD_DIR = "images/category/";

	public Category addCategory(String name, MultipartFile image) {
		Category category = new Category();
		if (categoryRepository.existsByName(category.getName())) {
			throw new CategoryDuplicationException();
		}
		category.setName(name);

		if (image != null && !image.isEmpty()) {
			try {
				Path uploadPath = Paths.get(UPLOAD_DIR + name);
				if (!Files.exists(uploadPath)) {
					Files.createDirectories(uploadPath);
				}
				String fileName = image.getOriginalFilename();
				Path filePath = uploadPath.resolve(fileName);
				Files.copy(image.getInputStream(), filePath);
				category.setImageUrl(filePath.toString());
			} catch (IOException e) {
				throw new RuntimeException("Failed to store image", e);
			}
		}

		return categoryRepository.save(category);
	}

	public void saveCategory(Category category) {
		if (categoryRepository.existsByName(category.getName())) {
			throw new CategoryDuplicationException();
		}
		category.setCreatedAt(LocalDateTime.now());
		category.setUpdatedAt(LocalDateTime.now());
		categoryRepository.save(category);
	}

	public List<Category> getCategories() {
		List<Category> categories = categoryRepository.findAll();
		return categories;
	}

	public Optional<Category> deleteCategory(UUID id) {
		Optional<Category> optionalCategory = categoryRepository.findById(id);
		if (optionalCategory.isEmpty()) {
			return optionalCategory;
		}
		boolean isRelatedWithAnotherProduct = productRepository.existsByCategories_CategoryId(id);

		if (isRelatedWithAnotherProduct) {
			throw new CategoryDeletionException();
		}
		categoryRepository.deleteById(id);
		return optionalCategory;
	}
	public Category editCategory(UUID categoryId, String name, MultipartFile image) {
		Optional<Category> optionalCategory = categoryRepository.findById(categoryId);
		
		if (!optionalCategory.isPresent()) {
			throw new CategoryNotFoundException(categoryId);
		}
		
		Category category = optionalCategory.get();
	
		if (name != null && !name.isBlank()) {
			category.setName(name);
		}

		if (image != null && !image.isEmpty()) {
			try {
				Path uploadPath = Paths.get(UPLOAD_DIR);
				if (!Files.exists(uploadPath)) {
					Files.createDirectories(uploadPath);
				}
				String fileName = image.getOriginalFilename();
				Path filePath = uploadPath.resolve(fileName);
				Files.copy(image.getInputStream(), filePath);
				category.setImageUrl(filePath.toString());
			} catch (IOException e) {
				throw new RuntimeException("Failed to store image", e);
			}
		}
		
		return categoryRepository.save(category);
	}
}
