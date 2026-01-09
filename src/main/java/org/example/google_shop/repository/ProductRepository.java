package org.example.google_shop.repository;


import edu.umd.cs.findbugs.annotations.NonNull;
import jakarta.validation.constraints.NotNull;
import org.example.google_shop.entity.order.Order;
import org.example.google_shop.entity.product.Color;
import org.example.google_shop.entity.product.Product;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product,Long>, JpaSpecificationExecutor<Product> {
    @Override
    @NonNull
    @EntityGraph(attributePaths = {"category", "color", "size"})
    List<Product> findAll();

    boolean existsByName(String name);

    List<Product> findByNameContainingIgnoreCase(String search);



    @Override
    @NotNull
    @EntityGraph(attributePaths = {"category", "color", "size"} )
    List<Product> findAll(@NotNull Specification<Product> spec);
}