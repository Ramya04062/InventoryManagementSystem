package org.example.Service;

import org.example.Entity.Category;
import org.example.Projection.CategoryItemCountProjection;
import org.example.Repository.CategoryRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class CategoryService {
    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    public Category getCategoryById(Long id) {
        return categoryRepository.findById(id).orElse(null);
    }

    public void saveCategory(Category category) {
        category.setCreatedAt(LocalDateTime.now());
        category.setUpdatedAt(LocalDateTime.now());
        categoryRepository.save(category);
    }

    public void deleteCategory(Long id) {
        if (categoryRepository.existsById(id)) {
            categoryRepository.deleteById(id);
        } else {
            throw new IllegalArgumentException("Category not found with id: " + id);
        }
    }

    public void updateCategory(Long id, Category updatedCategory) {
        Category existingCategory = categoryRepository.findById(id).orElse(null);
        if (existingCategory != null) {
            existingCategory.setName(updatedCategory.getName());
            existingCategory.setDescription(updatedCategory.getDescription());
            existingCategory.setUpdatedAt(LocalDateTime.now());
            categoryRepository.save(existingCategory);
        } else {
            // Optionally, throw exception or handle "not found" case
            throw new IllegalArgumentException("Category not found with id: " + id);
        }
    }

    public List<CategoryItemCountProjection> getCategoriesWithItemCount() {
        return categoryRepository.findCategoriesWithItemCount();
    }
}

