package com.bookingnest.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@RequiredArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "tags", uniqueConstraints = {
        @UniqueConstraint(
                name = "uk_tag_name",
                columnNames = "name"
        ),
        @UniqueConstraint(
                name = "uk_tag_slug",
                columnNames = "slug"
        )
})
public class Tag extends BaseEntity {

    @NotBlank(message = "tag name cannot be null")
    @Size(max = 50, message = "Max size of name allowed is 50")
    @Column(name = "name", length = 50, nullable = false)
    private String name;

    @NotBlank(message = "slug field cannot be null")
    @Column(name = "slug", length = 60, nullable = false)
    private String slug;

}
