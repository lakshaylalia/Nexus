package com.nexus.management.controller;

import com.nexus.management.dto.requestDto.TenantOrganizationRequest;
import com.nexus.management.dto.responseDto.OrganizationResponse;
import com.nexus.management.service.OrganizationService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/tenant/organization")
public class TenantOrganizationController {

    private OrganizationService organizationService;

    @Autowired
    public TenantOrganizationController(OrganizationService organizationService) {
        this.organizationService = organizationService;
    }

    @GetMapping
    public ResponseEntity<OrganizationResponse> getOwnOrganization() {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(organizationService.getOwnOrganization());
    }

    @PutMapping
    public ResponseEntity<OrganizationResponse> updateOwnOrganization(
            @Valid @RequestBody TenantOrganizationRequest request) {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(organizationService.updateOwnOrganization(request));
    }

}
