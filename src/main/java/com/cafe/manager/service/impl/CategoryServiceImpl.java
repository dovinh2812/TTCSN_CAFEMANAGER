package com.cafe.manager.service.impl;

import com.cafe.manager.dto.CategoryDTO;
import com.cafe.manager.entity.Category;
import com.cafe.manager.repository.CategoryRepository;
import com.cafe.manager.service.CategoryService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryServiceImpl(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    @Override
    public List<CategoryDTO> findAll() {
        return categoryRepository.findAll().stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public CategoryDTO findById(Long id) {
        Category c = categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy danh mục"));
        return toDto(c);
    }

    @Override
    public CategoryDTO create(CategoryDTO dto) {
        Category c = new Category();
        applyDto(dto, c);
        Category saved = categoryRepository.save(c);
        return toDto(saved);
    }

    @Override
    public CategoryDTO update(Long id, CategoryDTO dto) {
        Category c = categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy danh mục"));
        applyDto(dto, c);
        Category saved = categoryRepository.save(c);
        return toDto(saved);
    }

    @Override
    public void delete(Long id) {
        categoryRepository.deleteById(id);
    }

    private CategoryDTO toDto(Category c) {
        CategoryDTO dto = new CategoryDTO();
        dto.setId(c.getId());
        dto.setName(c.getName());
        dto.setDescription(c.getDescription());
        dto.setStatus(c.getStatus());
        return dto;
    }

    private void applyDto(CategoryDTO dto, Category c) {
        c.setName(dto.getName());
        c.setDescription(dto.getDescription());
        c.setStatus(dto.getStatus() != null ? dto.getStatus() : true);
    }
}
