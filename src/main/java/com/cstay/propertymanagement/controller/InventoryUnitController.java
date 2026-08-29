package com.cstay.propertymanagement.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.cstay.propertymanagement.dto.DormCreateRequest;
import com.cstay.propertymanagement.entity.InventoryUnit;
import com.cstay.propertymanagement.entity.User;
import com.cstay.propertymanagement.enums.InventoryStatus;
import com.cstay.propertymanagement.service.InventoryUnitService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/inventory")
@RequiredArgsConstructor
public class InventoryUnitController {

    private final InventoryUnitService inventoryUnitService;

    @PostMapping("/property/{propertyId}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'HOTEL_ADMIN')")
    public InventoryUnit addInventoryUnit(
            @RequestBody InventoryUnit inventoryUnit,
            @PathVariable Long propertyId,
            @AuthenticationPrincipal User user) {

        return inventoryUnitService.addInventoryUnit(
                inventoryUnit,
                propertyId,
                user
        );
    }

    @PostMapping("/properties/{propertyId}/dorms")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'HOTEL_ADMIN')")
    public ResponseEntity<List<InventoryUnit>> createDorms(
            @PathVariable Long propertyId,
            @Valid @RequestBody DormCreateRequest request,
            @AuthenticationPrincipal User user) {

        return ResponseEntity.ok(
                inventoryUnitService.createDorms(
                        propertyId,
                        request,
                        user
                )
        );
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'HOTEL_ADMIN')")
    public List<InventoryUnit> getAllInventoryUnits() {

        return inventoryUnitService.getAllInventoryUnits();
    }
    
    @PutMapping("/{inventoryId}/status")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'HOTEL_ADMIN')")
    public InventoryUnit updateInventoryStatus(
            @PathVariable Long inventoryId,
            @RequestParam InventoryStatus status,
            @AuthenticationPrincipal User user) {

        return inventoryUnitService.updateInventoryStatus(
                inventoryId,
                status,
                user
        );
    }
    
}