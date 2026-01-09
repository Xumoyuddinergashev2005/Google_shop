package org.example.google_shop.mapper;

import org.example.google_shop.dto.request.CategoryCreateRequest;
import org.example.google_shop.dto.response.CategoryResponse;
import org.example.google_shop.entity.product.Category;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CategoryMapper {

    CategoryResponse toResponse(Category category);

    List<CategoryResponse> toResponse(List<Category> categories);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "products", ignore = true)
    Category createCategory(CategoryCreateRequest request);
}