package net.genai.ecommerce.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;


import net.genai.ecommerce.Exception.CategoryNotFoundException;
import net.genai.ecommerce.dto.CategoryDto;
import net.genai.ecommerce.model.Category;
import net.genai.ecommerce.response.ErrorResponse;
import net.genai.ecommerce.response.OkResponse;
import net.genai.ecommerce.service.CategoryService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
@RequestMapping("/ecommerce")
@CrossOrigin(origins = { "http://localhost:4200/", "http://localhost:4300/", "http://dashboard.genai-test.site",
"http://genai-test.site" })
public class CategoryController {
    @Autowired
    private CategoryService categoryService;

    @PostMapping("/addcategory2")
    public ResponseEntity<?> addCategory2(
            @RequestParam("name") String name,
            @RequestParam(value = "image", required = false) MultipartFile image) {
        Category category = categoryService.addCategory(name, image);
        return ResponseEntity.ok(category);
    }

    @PostMapping("/addcategory")
    public ResponseEntity<?> addCategory(@RequestBody Category category) {
        categoryService.saveCategory(category);    
        return ResponseEntity.ok(category);
    }

    @GetMapping("/getCategories")
    public ResponseEntity<?> getCategories() {
        List<CategoryDto> categoryDtos = new ArrayList<>();
        List<Category> categories = categoryService.getCategories();
        for (Category category : categories) {
            CategoryDto categoryDto = new CategoryDto();
            categoryDto.setCategoryId(category.getCategoryId());
            categoryDto.setName(category.getName());
            categoryDto.setImageUrl(category.getImageUrl());
            categoryDtos.add(categoryDto);
        }
        return ResponseEntity.ok(categoryDtos);
    }

    @PostMapping("/delete/category")
    public ResponseEntity<?> deleteCategory(@RequestBody Category category) {
        System.out.println(category.toString());
        Optional<Category> deleteCategory = categoryService.deleteCategory(category.getCategoryId());
        if (deleteCategory.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ErrorResponse("Category with ID " + category.getCategoryId() + " not found."));
        }
        return ResponseEntity.ok(new OkResponse("the Category is deleted"));
    }
    @PatchMapping("/editCategory/{categoryId}")
public ResponseEntity<?> editCategory(
        @PathVariable UUID categoryId,
        @RequestParam("name") String name,
        @RequestParam(value = "image", required = false) MultipartFile image) {
    try {
        Category category = categoryService.editCategory(categoryId, name, image);
        return ResponseEntity.ok(category);
    } catch (CategoryNotFoundException e) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Category not found.");
    } catch (Exception e) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("An error occurred: " + e.getMessage());
    }
}
}
