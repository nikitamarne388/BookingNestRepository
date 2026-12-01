package com.bookingnest.controller.admin;

import com.bookingnest.dto.request.TagRequest;
import com.bookingnest.dto.response.AdminTagResponse;
import com.bookingnest.dto.response.PageResponse;
import com.bookingnest.service.TagService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/tags")
public class AdminTagController {

    @Autowired
    TagService tagService;

    @GetMapping()
    public ResponseEntity<PageResponse<AdminTagResponse>> getAllTags(@RequestParam(defaultValue = "0") int pageNumber,
                                                                     @RequestParam(defaultValue = "5") int pageSize,
                                                                     @RequestParam(defaultValue = "name") String sortBy,
                                                                     @RequestParam(defaultValue = "asc") String sortDir,
                                                                     @RequestParam(required = false) String q) {
        return ResponseEntity.ok(tagService.getAllTags(pageNumber, pageSize, sortBy, sortDir, q));
    }

    @GetMapping("/{id}")
    public ResponseEntity<AdminTagResponse> getTagById(@PathVariable Long id) {
        return ResponseEntity.ok(tagService.getTagById(id));
    }

    @PostMapping
    public ResponseEntity<AdminTagResponse> createTag(@Valid @RequestBody TagRequest request) {
        return new ResponseEntity<>(tagService.createTag(request), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<AdminTagResponse> updateTag(@Valid @RequestBody TagRequest updateTagRequest, @PathVariable Long id) {
        return ResponseEntity.ok(tagService.updateTag(updateTagRequest, id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTag(@PathVariable Long id) {
        tagService.deleteTag(id);
        return ResponseEntity.noContent().build();
    }
}
