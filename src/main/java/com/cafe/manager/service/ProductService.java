package com.cafe.manager.service;

import com.cafe.manager.dto.ProductDTO;
import java.util.List;

public interface ProductService {
    List<ProductDTO> findAll(String keyword);
    ProductDTO findById(Long id);
    ProductDTO create(ProductDTO dto);
    ProductDTO update(Long id, ProductDTO dto);
    void delete(Long id);
}
