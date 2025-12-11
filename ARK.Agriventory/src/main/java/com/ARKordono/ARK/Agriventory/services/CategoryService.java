package com.project.service.category;

import com.project.dto.category.CategoryCreateDTO;
import com.project.dto.category.CategoryDTO;

import java.util.List;

public interface CategoryService {
    CategoryDTO createCategory(CategoryCreateDTO dto);
    CategoryDTO getCategory(Long id);
    List<CategoryDTO> getAllCategories();
    CategoryDTO updateCategory(Long id, CategoryCreateDTO dto);
    void deleteCategory(Long id);
}
