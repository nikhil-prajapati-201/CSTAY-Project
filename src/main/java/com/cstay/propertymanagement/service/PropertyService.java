package com.cstay.propertymanagement.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.cstay.propertymanagement.entity.Property;
import com.cstay.propertymanagement.entity.User;
import com.cstay.propertymanagement.enums.Role;
import com.cstay.propertymanagement.exception.InvalidPropertyOperationException;
import com.cstay.propertymanagement.repository.PropertyRepository;
import com.cstay.propertymanagement.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PropertyService {

    private final PropertyRepository propertyRepository;
    private final UserRepository userRepository;

    public Property addProperty(Property property, Long adminId) {

        User admin = userRepository.findById(adminId)
                .orElseThrow(() ->
                        new InvalidPropertyOperationException("Admin not found"));

        if (admin.getRole() != Role.HOTEL_ADMIN) {
            throw new InvalidPropertyOperationException(
                    "Property can only be assigned to HOTEL_ADMIN"
            );
        }

        property.setAdmin(admin);

        return propertyRepository.save(property);
    }

    public List<Property> getAllProperties(User loggedInUser) {

        if (loggedInUser.getRole() == Role.SUPER_ADMIN) {
            return propertyRepository.findAll();
        }

        return propertyRepository.findByAdminId(loggedInUser.getId());
    }

    public Property getPropertyForOperation(
            Long propertyId,
            User loggedInUser) {

        Property property = propertyRepository.findById(propertyId)
                .orElseThrow(() ->
                        new InvalidPropertyOperationException("Property not found"));

        if (loggedInUser.getRole() == Role.SUPER_ADMIN) {
            return property;
        }

        if (property.getAdmin() == null
                || !property.getAdmin().getId().equals(loggedInUser.getId())) {

            throw new InvalidPropertyOperationException(
                    "You are not authorized to operate on this property");
        }

        return property;
    }
}