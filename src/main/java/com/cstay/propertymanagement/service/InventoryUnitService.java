package com.cstay.propertymanagement.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.cstay.propertymanagement.dto.DormCreateRequest;
import com.cstay.propertymanagement.entity.InventoryUnit;
import com.cstay.propertymanagement.entity.Property;
import com.cstay.propertymanagement.entity.User;
import com.cstay.propertymanagement.enums.InventoryStatus;
import com.cstay.propertymanagement.enums.InventoryType;
import com.cstay.propertymanagement.enums.PropertyType;
import com.cstay.propertymanagement.exception.InvalidPropertyOperationException;
import com.cstay.propertymanagement.repository.InventoryUnitRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class InventoryUnitService {

    private final InventoryUnitRepository inventoryUnitRepository;
    private final PropertyService propertyService;

    public InventoryUnit addInventoryUnit(
            InventoryUnit inventoryUnit,
            Long propertyId,
            User loggedInUser) {

        Property property =
                propertyService.getPropertyForOperation(
                        propertyId,
                        loggedInUser
                );

        inventoryUnit.setProperty(property);

        return inventoryUnitRepository.save(inventoryUnit);
    }

    public List<InventoryUnit> getAllInventoryUnits() {
        return inventoryUnitRepository.findAll();
    }

    public List<InventoryUnit> createDorms(
            Long propertyId,
            DormCreateRequest request,
            User loggedInUser) {

        Property property =
                propertyService.getPropertyForOperation(
                        propertyId,
                        loggedInUser
                );

        if (property.getType() != PropertyType.HOSTEL) {

            throw new InvalidPropertyOperationException(
                    "Dorms can only be created for HOSTEL properties"
            );
        }

        List<InventoryUnit> units = new ArrayList<>();

        for (int i = 0; i < request.getTotalBeds(); i++) {

            InventoryUnit unit = new InventoryUnit();

            unit.setUnitName(
                    request.getDormName()
                            + "-"
                            + (char) ('A' + i)
            );

            unit.setType(InventoryType.BED);

            unit.setStatus(InventoryStatus.AVAILABLE);

            unit.setProperty(property);

            units.add(unit);
        }

        return inventoryUnitRepository.saveAll(units);
    }
    
    public InventoryUnit updateInventoryStatus(
            Long inventoryId,
            InventoryStatus status,
            User user) {

        InventoryUnit inventoryUnit = inventoryUnitRepository.findById(inventoryId)
                .orElseThrow(() -> new RuntimeException("Inventory unit not found"));

        inventoryUnit.setStatus(status);

        return inventoryUnitRepository.save(inventoryUnit);
    }
}