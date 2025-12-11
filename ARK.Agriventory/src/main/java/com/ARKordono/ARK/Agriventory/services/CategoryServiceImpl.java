package com.project.service.category;

import com.project.dto.category.CategoryCreateDTO;
import com.project.dto.category.CategoryDTO;
import com.project.entity.Category;
import com.project.mapper.CategoryMapper;
import com.project.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository repo;

    @Override
    public CategoryDTO createCategory(CategoryCreateDTO dto) {
        return CategoryMapper.toDTO(repo.save(CategoryMapper.toEntity(dto)));
    }

    @Override
    public CategoryDTO getCategory(Long id) {
        return CategoryMapper.toDTO(
                repo.findById(id).orElseThrow(() -> new RuntimeException("Category not found"))
        );
    }

    @Override
    public List<CategoryDTO> getAllCategories() {
        return CategoryMapper.toDTOList(repo.findAll());
    }

    @Override
    public CategoryDTO updateCategory(Long id, CategoryCreateDTO dto) {
        Category cat = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not found"));
        CategoryMapper.updateEntity(cat, dto);
        return CategoryMapper.toDTO(repo.save(cat));
    }

    @Override
    public void deleteCategory(Long id) {
        repo.deleteById(id);
    }
}
