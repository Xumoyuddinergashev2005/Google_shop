package org.example.google_shop.repository;

import org.example.google_shop.entity.product.Product;
import org.springframework.data.jpa.domain.Specification;

import java.math.BigDecimal;
public class ProductSpecification {

    public static Specification<Product> filterProducts(
            String search,
            BigDecimal minPrice,
            BigDecimal maxPrice,
            Long categoryId,
            Long colorId,
            Long sizeId,
            Boolean inStock
    ) {
        return (root, query, criteriaBuilder) -> {

            var predicates = criteriaBuilder.conjunction();

            // 🔍 SEARCH (name bo‘yicha)
            if (search != null && !search.trim().isEmpty()) {
                String pattern = "%" + search.toLowerCase() + "%";
                predicates = criteriaBuilder.and(predicates,
                        criteriaBuilder.like(criteriaBuilder.lower(root.get("name")), pattern));
            }

            // 💰 MIN PRICE
            if (minPrice != null) {
                predicates = criteriaBuilder.and(predicates,
                        criteriaBuilder.greaterThanOrEqualTo(root.get("price"), minPrice));
            }

            // 💰 MAX PRICE
            if (maxPrice != null) {
                predicates = criteriaBuilder.and(predicates,
                        criteriaBuilder.lessThanOrEqualTo(root.get("price"), maxPrice));
            }

            // 📦 CATEGORY
            if (categoryId != null) {
                predicates = criteriaBuilder.and(predicates,
                        criteriaBuilder.equal(root.get("category").get("id"), categoryId));
            }

            // 🎨 COLOR
            if (colorId != null) {
                predicates = criteriaBuilder.and(predicates,
                        criteriaBuilder.equal(root.get("color").get("id"), colorId));
            }

            // 📏 SIZE
            if (sizeId != null) {
                predicates = criteriaBuilder.and(predicates,
                        criteriaBuilder.equal(root.get("size").get("id"), sizeId));
            }

            // 📦 IN STOCK
            if (inStock != null) {
                if (inStock) {
                    predicates = criteriaBuilder.and(predicates,
                            criteriaBuilder.greaterThan(root.get("quantity"), 0));
                } else {
                    predicates = criteriaBuilder.and(predicates,
                            criteriaBuilder.equal(root.get("quantity"), 0));
                }
            }

            return predicates;
        };
    }
}
