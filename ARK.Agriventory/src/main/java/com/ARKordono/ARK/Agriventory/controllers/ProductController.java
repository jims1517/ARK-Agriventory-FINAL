package com.ark.agriventory.controllers;

import com.nav.agriventory.dto.product.ProductCreateDTO;
import com.nav.agriventory.dto.product.ProductDTO;
import com.nav.agriventory.services.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    private final ProductService service;
    public ProductController(ProductService service) { this.service = service; }

    @GetMapping
    public List<ProductDTO> all() { return service.findAll(); }

    @GetMapping("/{id}")
    public ProductDTO get(@PathVariable Integer id) { return service.findById(id); }

    @PostMapping
    public ProductDTO create(@RequestBody ProductCreateDTO dto) { return service.create(dto); }

    @PutMapping("/{id}")
    public ProductDTO update(@PathVariable Integer id, @RequestBody ProductCreateDTO dto) { return service.update(id, dto); }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) { service.delete(id); }
}
