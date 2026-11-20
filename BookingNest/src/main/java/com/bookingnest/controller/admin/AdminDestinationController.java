package com.bookingnest.controller.admin;

import com.bookingnest.dto.request.DestinationRequest;
import com.bookingnest.dto.response.AdminDestinationResponse;
import com.bookingnest.mapper.DestinationMapper;
import com.bookingnest.service.DestinationService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/destinations")
public class AdminDestinationController {

    DestinationService destinationService;

    public AdminDestinationController(DestinationService destinationService) {
        this.destinationService = destinationService;
    }

    @GetMapping()
    public ResponseEntity<List<AdminDestinationResponse>> getAllDestinations(@RequestParam(defaultValue = "0") int pageNumber,
                                                                             @RequestParam(defaultValue = "5") int pageSize,
                                                                             @RequestParam(defaultValue = "name") String sortBy,
                                                                             @RequestParam(defaultValue = "asc") String sortDir,
                                                                             @RequestParam(required = false) Boolean active,
                                                                             @RequestParam(required = false) Boolean popular,
                                                                             @RequestParam(required = false) String countryCode,
                                                                             @RequestParam(required = false) String q) {
         return ResponseEntity.ok(destinationService.findAllDestinations(pageNumber, pageSize, sortBy, sortDir,active, popular, countryCode, q));
    }

    @GetMapping("/{id}")
    public ResponseEntity<AdminDestinationResponse> getDestinationById(@PathVariable Long id) {
        return ResponseEntity.ok(destinationService.findDestinationById(id));
    }

    @PostMapping
    public ResponseEntity<AdminDestinationResponse> createDestination(@Valid @RequestBody DestinationRequest destinationRequest) {
        AdminDestinationResponse response = destinationService.createDestination(destinationRequest);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<AdminDestinationResponse> updateDestination(@RequestBody DestinationRequest updateDestinationRequest, @PathVariable Long id){
        AdminDestinationResponse response = destinationService.updateDestination(updateDestinationRequest, id);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDestination(@PathVariable Long id) {
        destinationService.deleteDestination(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<AdminDestinationResponse> updateDestinationIsActiveFlag(@RequestBody DestinationRequest updateDestinationIsActiveRequest,
                                                                                  @PathVariable Long id) {
        AdminDestinationResponse response = destinationService.updateDestinationIsActiveStatus(id, updateDestinationIsActiveRequest.getActive());
        return ResponseEntity.ok(response);
    }

    @PatchMapping("/{id}/popular")
    public ResponseEntity<AdminDestinationResponse> updateDestinationIsPopularFlag(@RequestBody DestinationRequest updateDestinationIsPopularRequest,
                                                                                   @PathVariable Long id) {
        AdminDestinationResponse response = destinationService.updateDestinationIsPopularStatus(id, updateDestinationIsPopularRequest.getPopular());
        return ResponseEntity.ok(response);
    }
}
