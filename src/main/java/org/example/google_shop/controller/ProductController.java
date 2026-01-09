package org.example.google_shop.controller;

import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.google_shop.dto.request.OrderFilterRequest;
import org.example.google_shop.dto.request.ProductFilterRequest;
import org.example.google_shop.entity.order.Status;
import org.example.google_shop.entity.user.User;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.example.google_shop.dto.request.ProductCreateRequest;
import org.example.google_shop.dto.response.SuccessResponse;
import org.example.google_shop.service.ProductService;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/product")
@RequiredArgsConstructor
@Tag(name = "Product")
public class ProductController {

    private final ProductService productService;

    @GetMapping
    public ResponseEntity<?> getAll(
            @RequestParam(required = false) String search,
            @RequestParam(required = false) BigDecimal minPrice,
            @RequestParam(required = false) BigDecimal maxPrice,
            @RequestParam(required = false) Long colorId,
            @RequestParam(required = false) Long categoryId,
            @RequestParam(required = false) Long sizeId,
            @RequestParam(required = false) Boolean inStock

    ) {
        ProductFilterRequest filterRequest = ProductFilterRequest.builder()
                .search(search)
                .minPrice(minPrice)
                .maxPrice(maxPrice)
                .colorId(colorId)
                .categoryId(categoryId)
                .sizeId(sizeId)
                .inStock(inStock)
                .build();

        return ResponseEntity.ok(productService.getAll(filterRequest));
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> get(@PathVariable Long id) {
        return ResponseEntity.ok(productService.getById(id));
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> create(@Valid @RequestBody ProductCreateRequest request) {
        productService.create(request);
        return ResponseEntity.ok(SuccessResponse.ok("Product created successfully"));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        productService.delete(id);
        return ResponseEntity.ok(SuccessResponse.ok("Product deleted successfully"));
    }
}