package com.cstay.propertymanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cstay.propertymanagement.entity.InventoryUnit;

@Repository
public interface InventoryUnitRepository extends JpaRepository<InventoryUnit, Long>{

}
