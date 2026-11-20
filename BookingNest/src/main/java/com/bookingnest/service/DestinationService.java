package com.bookingnest.service;

import com.bookingnest.dto.request.DestinationRequest;
import com.bookingnest.dto.response.AdminDestinationResponse;

import java.util.List;

public interface DestinationService {

    public List<AdminDestinationResponse> findAllDestinations(int pageNumber, int pageSize, String sortBy, String sortDir, Boolean active, Boolean popular, String countryCode, String q);

    public AdminDestinationResponse findDestinationById(Long id);

    public AdminDestinationResponse createDestination(DestinationRequest destinationRequest);

    public AdminDestinationResponse updateDestination(DestinationRequest updateDestinationRequest, Long id);

    public void deleteDestination(Long id);

    public AdminDestinationResponse updateDestinationIsActiveStatus(Long id, boolean isActive);

    public AdminDestinationResponse updateDestinationIsPopularStatus(Long id, boolean isPopular);
}
