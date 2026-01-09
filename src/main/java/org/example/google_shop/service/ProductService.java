package org.example.google_shop.service;

import lombok.RequiredArgsConstructor;
import org.example.google_shop.dto.request.ProductCreateRequest;
import org.example.google_shop.dto.request.ProductFilterRequest;
import org.example.google_shop.dto.response.ProductResponse;
import org.example.google_shop.entity.product.Product;
import org.example.google_shop.exception.ConflictException;
import org.example.google_shop.exception.NotFoundException;
import org.example.google_shop.mapper.ProductMapper;
import org.example.google_shop.repository.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final ColorRepository colorRepository;
    private final SizeRepository sizeRepository;
    private final ProductMapper productMapper;

    public void create(ProductCreateRequest request) {
        if (productRepository.existsByName(request.name())) {
            throw new ConflictException("Product with this name already exists");
        }

        if (!categoryRepository.existsById(request.categoryId())) {
            throw new NotFoundException("Category not found");
        }

        if (!sizeRepository.existsById(request.sizeId())) {
            throw new NotFoundException("Size not found");
        }

        if (!colorRepository.existsById(request.colorId())) {
            throw new NotFoundException("Color not found");
        }

        Product product = productMapper.createProduct(request);
        productRepository.save(product);
    }

    public List<ProductResponse> getAll(ProductFilterRequest filter) {
        var specification = ProductSpecification.filterProducts(
                filter.search(),
                filter.minPrice(),
                filter.maxPrice(),
                filter.categoryId(),
                filter.colorId(),
                filter.sizeId(),
                filter.inStock()
        );


        List<Product> products = productRepository.findAll(specification);
        return productMapper.toResponse(products);
    }

    public ProductResponse getById(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Product not found"));

        return productMapper.toResponse(product);
    }

    public void delete(Long id) {
        if (!productRepository.existsById(id)) {
            throw new NotFoundException("Product not found");
        }
        productRepository.deleteById(id);
    }

}