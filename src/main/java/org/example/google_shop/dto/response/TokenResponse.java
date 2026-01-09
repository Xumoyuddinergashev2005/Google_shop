package org.example.google_shop.dto.response;
import lombok.Builder;

@Builder
public record TokenResponse(
        String token
) {
}