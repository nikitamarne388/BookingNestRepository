package com.bookingnest.dto.request;

import lombok.*;

import java.math.BigDecimal;

@Data
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class DestinationRequest {

    private String name;
    private String country;
    private String countryCode;
    private String timezone;
    private String description;
    private BigDecimal latitude;
    private BigDecimal longitude;
    private String imageUrl;
    private Boolean popular;
    private Boolean active;
}
