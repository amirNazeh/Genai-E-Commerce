package net.genai.ecommerce.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import net.genai.ecommerce.Exception.CategoryDuplicationException;
import net.genai.ecommerce.model.Category;
import net.genai.ecommerce.repository.CategoryRepository;

@Service
public class CategoryService {
	@Autowired
	private CategoryRepository categoryRepository;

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
		categoryRepository.deleteById(id);
		return optionalCategory;
	}
}
