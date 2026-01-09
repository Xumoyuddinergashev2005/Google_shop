package org.example.google_shop.mapper;


import org.example.google_shop.dto.request.SizeCreateRequest;
import org.example.google_shop.dto.response.SizeResponse;
import org.example.google_shop.entity.product.Size;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface SizeMapper {

    SizeResponse toResponse(Size size);

    List<SizeResponse> toResponse(List<Size> sizes);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "products", ignore = true)
    Size createSize(SizeCreateRequest request);
}