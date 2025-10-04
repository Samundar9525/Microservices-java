package com.javaDemo.inventory.repository;

import com.javaDemo.inventory.Models.InventoryModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InventoryRepository extends JpaRepository<InventoryModel,String> {
}
