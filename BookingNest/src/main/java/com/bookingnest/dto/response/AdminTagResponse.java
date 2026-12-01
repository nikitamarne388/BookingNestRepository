package com.bookingnest.dto.response;

import lombok.Data;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Data
@RequiredArgsConstructor
@Getter
public class AdminTagResponse {

    private String id;
    private String name;
    private String slug;
    private String createdAt;

}
