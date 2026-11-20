package com.bookingnest.entity;

import com.bookingnest.validation.bean.ValidTimeZone;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import org.hibernate.validator.constraints.URL;
import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@RequiredArgsConstructor
@Entity
@Table(name = "destinations", uniqueConstraints = {
        @UniqueConstraint(
                name = "uk_destination_slug",
                columnNames = "slug"
        )
}, indexes = {
        @Index(
                name = "idx_destination_popular",
                columnList = "popular, active"
        )
})
public class Destination extends BaseEntity {

    @NotBlank(message = "Destination name cannot be blank.")
    @Size(min = 3, max = 150, message = "Destination name should be minimum 3 letters and maximum 150 letters.")
    @Column(name = "name", nullable = false, length = 150)
    private String name;

    @Column(name = "slug", nullable = false, length = 180)
    private String slug;

    @NotBlank(message = "Country cannot be blank.")
    @Column(name = "country", nullable = false, length = 100)
    private String country;

    @NotBlank(message = "Country code cannot be blank.")
    @Pattern(regexp = "^[A-Z]{2}$", message = "Country code must contain exactly 2 uppercase letters")
    @Column(name = "country_code", nullable = false, length = 2)
    private String countryCode;

    @NotBlank(message = "timezone cannot be blank.")
    @Column(name = "timezone", nullable = false, length = 50)
    @ValidTimeZone
    private String timezone;

    @Column(name = "description")
    private String description;

    @DecimalMin(value = "-90", message = "Incorrect Latitude value. Min is -90 and max is 90" )
    @DecimalMax(value = "90", message = "Incorrect Latitude value. Min is -90 and max is 90" )
    @Column(name = "latitude")
    private BigDecimal latitude;

    @DecimalMin(value = "-180", message = "Incorrect longitude value. Min is -180 and max is 180" )
    @DecimalMax(value = "180", message = "Incorrect longitude value. Min is -180 and max is 180" )
    @Column(name = "longitude")
    private BigDecimal longitude;

    @URL(message = "image_url is not a valid URL")
    @Column(name = "image_url", length = 500)
    private String imageUrl;


    @Column(name = "popular" , nullable = false)
    private Boolean popular = false;

    @Column(name = "active", nullable = false)
    private Boolean active = true;

}
