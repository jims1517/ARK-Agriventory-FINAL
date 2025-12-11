package com.project.service.product;

import com.project.dto.product.ProductCreateDTO;
import com.project.dto.product.ProductDTO;

import java.util.List;

public interface ProductService {
    ProductDTO createProduct(ProductCreateDTO dto);
    ProductDTO getProduct(Long id);
    List<ProductDTO> getAllProducts();
    ProductDTO updateProduct(Long id, ProductCreateDTO dto);
    void deleteProduct(Long id);
}
