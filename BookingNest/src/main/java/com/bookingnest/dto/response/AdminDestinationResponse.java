package com.bookingnest.dto.response;

import lombok.*;

import java.math.BigDecimal;
import java.time.Instant;

@Getter
@Setter
@NoArgsConstructor
@Data
public class AdminDestinationResponse {

    private String name;
    private String slug;
    private String country;
    private String countryCode;
    private String timezone;
    private String description;
    private BigDecimal latitude;
    private BigDecimal longitude;
    private String imageUrl;
    private Boolean popular;
    private Boolean active;
    private Instant createdAt;
    private Instant updatedAt;

}
