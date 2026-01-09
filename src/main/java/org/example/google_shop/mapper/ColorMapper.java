package org.example.google_shop.mapper;

import org.example.google_shop.dto.request.ColorCreateRequest;
import org.example.google_shop.dto.response.ColorResponse;
import org.example.google_shop.entity.product.Color;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ColorMapper {

    ColorResponse toResponse(Color color);

    List<ColorResponse> toResponse(List<Color> colors);


    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "products", ignore = true)
    Color createColor(ColorCreateRequest color);


}