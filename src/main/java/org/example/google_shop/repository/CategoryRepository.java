package org.example.google_shop.repository;


import org.example.google_shop.entity.product.Category;
import org.example.google_shop.entity.product.Size;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoryRepository extends JpaRepository<Category,Long> {

    boolean existsByName(String name);

    

}
