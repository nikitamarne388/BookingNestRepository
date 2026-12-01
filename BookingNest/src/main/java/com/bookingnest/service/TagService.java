package com.bookingnest.service;

import com.bookingnest.dto.request.TagRequest;
import com.bookingnest.dto.response.AdminTagResponse;
import com.bookingnest.dto.response.PageResponse;

import java.util.List;

public interface TagService {

    PageResponse<AdminTagResponse> getAllTags(int pageNumber, int pageSize, String sortBy, String sortDir, String q);

    AdminTagResponse getTagById(Long id);

    AdminTagResponse createTag(TagRequest request);

    AdminTagResponse updateTag(TagRequest request, Long id);

    void deleteTag(Long id);
}
