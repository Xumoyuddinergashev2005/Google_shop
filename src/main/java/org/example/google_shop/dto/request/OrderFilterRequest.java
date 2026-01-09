package org.example.google_shop.dto.request;


import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import org.example.google_shop.entity.order.Status;

import java.time.LocalDateTime;

@Builder
public record OrderFilterRequest(
        @JsonProperty("search")
        String search,
        @JsonProperty("status")
        String status,
        @JsonProperty("from_date")
        LocalDateTime fromDate,
        @JsonProperty("to_date")
        LocalDateTime toDate

) {
}
