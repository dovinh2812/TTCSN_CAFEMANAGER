package com.cafe.manager.service.impl;

import com.cafe.manager.dto.ProductDTO;
import com.cafe.manager.entity.Category;
import com.cafe.manager.entity.Product;
import com.cafe.manager.repository.CategoryRepository;
import com.cafe.manager.repository.ProductRepository;
import com.cafe.manager.service.ProductService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    public ProductServiceImpl(ProductRepository productRepository, CategoryRepository categoryRepository) {
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
    }

    @Override
    public List<ProductDTO> findAll(String keyword) {
        if (keyword != null && !keyword.isBlank()) {
            return productRepository.findByNameContainingIgnoreCase(keyword).stream()
                    .map(this::toDto)
                    .collect(Collectors.toList());
        }
        return productRepository.findAll().stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public ProductDTO findById(Long id) {
        Product p = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy sản phẩm"));
        return toDto(p);
    }

    @Override
    public ProductDTO create(ProductDTO dto) {
        Product p = new Product();
        applyDto(dto, p);
        Product saved = productRepository.save(p);
        return toDto(saved);
    }

    @Override
    public ProductDTO update(Long id, ProductDTO dto) {
        Product p = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy sản phẩm"));
        applyDto(dto, p);
        Product saved = productRepository.save(saved = p);
        return toDto(saved);
    }

    @Override
    public void delete(Long id) {
        productRepository.deleteById(id);
    }

    private ProductDTO toDto(Product p) {
        ProductDTO dto = new ProductDTO();
        dto.setId(p.getId());
        dto.setCategoryId(p.getCategory() != null ? p.getCategory().getId() : null);
        dto.setName(p.getName());
        dto.setSize(p.getSize());
        dto.setPrice(p.getPrice());
        dto.setStatus(p.getStatus());
        return dto;
    }

    private void applyDto(ProductDTO dto, Product p) {
        Category c = categoryRepository.findById(dto.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Không tìm thấy danh mục"));
        p.setCategory(c);
        p.setName(dto.getName());
        p.setSize(dto.getSize());
        p.setPrice(dto.getPrice());
        p.setStatus(dto.getStatus() != null ? dto.getStatus() : true);
    }
}
