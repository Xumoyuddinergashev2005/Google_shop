package org.example.google_shop.repository;


import jakarta.validation.constraints.NotBlank;
import org.example.google_shop.entity.product.Color;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface ColorRepository extends JpaRepository<Color,Long>, JpaSpecificationExecutor<Color> {

    boolean existsByName(@NotBlank String name);


}
