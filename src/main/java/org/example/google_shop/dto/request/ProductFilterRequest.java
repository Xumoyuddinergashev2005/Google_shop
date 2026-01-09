package org.example.google_shop.dto.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Builder

public record ProductFilterRequest(
         String search,
         BigDecimal minPrice,
         BigDecimal maxPrice,
         Long categoryId,
         Long colorId,
         Long sizeId,
         Boolean inStock
){
}

