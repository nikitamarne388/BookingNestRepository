package com.bookingnest.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@RequiredArgsConstructor
@Data
@Getter
@Setter
public class TagRequest {

    @Size(max = 50, message = "Max size of name allowed is 50")
    @NotBlank(message = "Tag name cannot be blank")
    private String name;
}
