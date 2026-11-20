package com.bookingnest.service.impl;

import com.bookingnest.dto.request.DestinationRequest;
import com.bookingnest.dto.response.AdminDestinationResponse;
import com.bookingnest.entity.Destination;
import com.bookingnest.exception.BusinessRuleException;
import com.bookingnest.exception.DuplicateResourceException;
import com.bookingnest.exception.ResourceNotFoundException;
import com.bookingnest.exception.UnprocessableException;
import com.bookingnest.helper.SlugGenerator;
import com.bookingnest.mapper.DestinationMapper;
import com.bookingnest.repository.DestinationRepository;
import com.bookingnest.service.DestinationService;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;

@Service
public class DestinationServiceImpl implements DestinationService {

    DestinationRepository destinationRepository;
    SlugGenerator slugGenerator;
    DestinationMapper destinationMapper;

    private static final Set<String> SORTABLE_FIELDS = Set.of("name", "country", "createdAt", "popular");
    private static final int MAX_PAGE_SIZE = 100;

    DestinationServiceImpl(DestinationRepository destinationRepository, SlugGenerator slugGenerator, DestinationMapper destinationMapper){
        this.destinationRepository = destinationRepository;
        this.slugGenerator = slugGenerator;
        this.destinationMapper = destinationMapper;
    }

    @Override
    public List<AdminDestinationResponse> findAllDestinations(int pageNumber, int pageSize, String sortBy, String sortDir,
                                    Boolean active, Boolean popular, String countryCode, String q) {

        if(!SORTABLE_FIELDS.contains(sortBy)) {
            throw new BusinessRuleException("Cannot sort by '" + sortBy + "'. Allowed only : " + SORTABLE_FIELDS);
        }

        int safeSize = Math.min(Math.max(pageSize, 1), MAX_PAGE_SIZE);

        Sort sort = Sort.by("desc".equalsIgnoreCase(sortDir) ? Sort.Direction.DESC : Sort.Direction.ASC, sortBy).and(Sort.by("id"));

        Pageable pageable = PageRequest.of(pageNumber, safeSize, sort);

        Page<Destination> page = destinationRepository.searchDestination(active, popular, countryCode, q, pageable);

        return destinationMapper.toAdminResponseList(page.getContent());
    }

    @Override

    public AdminDestinationResponse findDestinationById(Long id) {
        Destination destination = destinationRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Destination Id Not Found : " + id));
        return destinationMapper.toAdminResponse(destination);
    }

    @Override
    public AdminDestinationResponse createDestination(DestinationRequest destinationRequest) {

        if(destinationRequest.getName() != null && destinationRepository.existsByNameIgnoreCase(destinationRequest.getName().trim())){
            throw new DuplicateResourceException("Destination","name",destinationRequest.getName());
        }

        Destination destination = destinationMapper.toEntity(destinationRequest);

        String slug = slugGenerator.generate(destinationRequest.getName());
        if(destinationRepository.existsBySlug(slug)){
            throw new DuplicateResourceException("Destination", "slug", slug);
        }else{
            destination.setSlug(slug);
        }

        return destinationMapper.toAdminResponse(destinationRepository.save(destination));

    }

    @Override
    public AdminDestinationResponse updateDestination(DestinationRequest updateDestinationRequest, Long id) {

        Destination destination = destinationRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Destination id not found : " + id));

        if(updateDestinationRequest.getName() != null && destinationRepository.existsByNameIgnoreCaseAndIdNot(updateDestinationRequest.getName().trim(), id)){
            throw new DuplicateResourceException("Destination", "name", updateDestinationRequest.getName());
        }

        Destination updatedDestination = destinationMapper.updateEntity(updateDestinationRequest, destination);

        String slug = slugGenerator.generate(updateDestinationRequest.getName());
        if(destinationRepository.existsBySlugAndIdNot(slug, id)){
            throw new DuplicateResourceException("Destination", "Slug", slug);
        }else{
            updatedDestination.setSlug(slug);
        }

        return destinationMapper.toAdminResponse(destinationRepository.save(updatedDestination));
    }

    @Override
    public void deleteDestination(Long id) {
        Destination destination = destinationRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Destination id not found " + id));
        destinationRepository.delete(destination);
    }

    @Override
    @Transactional
    public AdminDestinationResponse updateDestinationIsActiveStatus(Long id, boolean isActive) {

        Destination destination = destinationRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Destination not found with id : " + id));
        int rowCount = destinationRepository.updateDestinationIsActive(isActive, id);
        if(rowCount == 0) {
            throw new UnprocessableException("Failed to update the Destination. Please try again");
        }
        return destinationMapper.toAdminResponse(destinationRepository.findById(id).orElseThrow(() ->
                new ResourceNotFoundException("Destination not found with id : " + id)));
    }

    @Override

    @Transactional
    public AdminDestinationResponse updateDestinationIsPopularStatus(Long id, boolean isPopular) {

        Destination destination = destinationRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Destination not found with id : " + id));
        int rowCount = destinationRepository.updateDestinationIsPopular(isPopular, id);

        if(rowCount == 0) {
            throw new UnprocessableException("Failed to update Destination. Please try again");
        }

        return destinationMapper.toAdminResponse(destinationRepository.findById(id).orElseThrow(() ->
                new ResourceNotFoundException("Destination not found with id : " + id)));
    }

}
