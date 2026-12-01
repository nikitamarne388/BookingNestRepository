package com.bookingnest.service.impl;

import com.bookingnest.dto.request.TagRequest;
import com.bookingnest.dto.response.AdminTagResponse;
import com.bookingnest.dto.response.PageResponse;
import com.bookingnest.entity.Tag;
import com.bookingnest.exception.BusinessRuleException;
import com.bookingnest.exception.DuplicateResourceException;
import com.bookingnest.exception.ResourceNotFoundException;
import com.bookingnest.helper.SlugGenerator;
import com.bookingnest.mapper.TagMapper;
import com.bookingnest.repository.TagRepository;
import com.bookingnest.service.TagService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;

@Service
public class TagServiceImpl implements TagService {

    private static final Set<String> SORTABLE_FIELDS = Set.of("name", "createdAt");
    private static final Integer MAX_PAGE_SIZE = 100;

    TagRepository tagRepository;
    TagMapper tagMapper;
    SlugGenerator slugGenerator;

    public TagServiceImpl(TagRepository repository, TagMapper tagMapper, SlugGenerator slugGenerator){
        this.tagRepository = repository;
        this.tagMapper = tagMapper;
        this.slugGenerator = slugGenerator;
    }

    @Override
    public PageResponse<AdminTagResponse> getAllTags(int pageNumber, int pageSize, String sortBy, String sortDir, String q) {

        if(!SORTABLE_FIELDS.contains(sortBy)) {
            throw new BusinessRuleException("Cannot sort by '" + sortBy + "'. Allowed only : " + SORTABLE_FIELDS);
        }

        int safeSize = Math.min(Math.max(pageSize, 1), MAX_PAGE_SIZE);

        Sort sort = Sort.by("desc".equalsIgnoreCase(sortDir) ? Sort.Direction.DESC : Sort.Direction.ASC, sortBy).and(Sort.by("id"));

        Pageable pageable = PageRequest.of(pageNumber, safeSize, sort);

        Page<Tag> page = tagRepository.searchTags(q, pageable);

        return PageResponse.of(page, tagMapper.toAdminResponseList(page.getContent()));
    }

    @Override
    public AdminTagResponse getTagById(Long id) {
        return tagMapper.toAdminResponse(tagRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("tag id not found in the database")));
    }

    @Override
    public AdminTagResponse createTag(TagRequest request) {

        if(tagRepository.existsByNameIgnoreCase(request.getName())){
            throw new DuplicateResourceException("Tag already exists with name : " + request.getName());
        }

        String slug = slugGenerator.generate(request.getName());

        if(tagRepository.existsBySlugIgnoreCase(slug)) {
            throw new DuplicateResourceException("Tag with slug : " + slug + " already exists");
        }

        Tag tag = tagMapper.toEntity(request);
        tag.setSlug(slug);
        tag.setName(request.getName());
        return tagMapper.toAdminResponse(tagRepository.save(tag));
    }

    @Override
    public AdminTagResponse updateTag(TagRequest request, Long id) {

        Tag tag = tagRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Tag id not found in the database"));

        if(tagRepository.existsByNameAndIdNot(request.getName(), id)) {
            throw new DuplicateResourceException("Tag already exists with name : " + request.getName());
        }

        String slug = slugGenerator.generate(request.getName());

        if(tagRepository.existsBySlugAndIdNot(slug, id)) {
            throw new DuplicateResourceException("Tag with slug : " + slug + " already exists");
        }

        tag.setName(request.getName());
        tag.setSlug(slug);

        return tagMapper.toAdminResponse(tagRepository.save(tag));
    }

    @Override
    public void deleteTag(Long id) {
        Tag tag = tagRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Tag id not found " + id));
        tagRepository.delete(tag);
    }
}
