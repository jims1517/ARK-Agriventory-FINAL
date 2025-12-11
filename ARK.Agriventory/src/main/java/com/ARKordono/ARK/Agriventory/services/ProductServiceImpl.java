package com.project.service.product;

import com.project.dto.product.ProductCreateDTO;
import com.project.dto.product.ProductDTO;
import com.project.entity.Product;
import com.project.mapper.ProductMapper;
import com.project.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository repo;

    @Override
    public ProductDTO createProduct(ProductCreateDTO dto) {
        Product saved = repo.save(ProductMapper.toEntity(dto));
        return ProductMapper.toDTO(saved);
    }

    @Override
    public ProductDTO getProduct(Long id) {
        return ProductMapper.toDTO(
                repo.findById(id).orElseThrow(() -> new RuntimeException("Product not found"))
        );
    }

    @Override
    public List<ProductDTO> getAllProducts() {
        return ProductMapper.toDTOList(repo.findAll());
    }

    @Override
    public ProductDTO updateProduct(Long id, ProductCreateDTO dto) {
        Product product = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
        ProductMapper.updateEntity(product, dto);
        return ProductMapper.toDTO(repo.save(product));
    }

    @Override
    public void deleteProduct(Long id) {
        repo.deleteById(id);
    }
}
