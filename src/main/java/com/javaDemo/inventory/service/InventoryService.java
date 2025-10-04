package com.javaDemo.inventory.service;


import com.javaDemo.inventory.Models.InventoryModel;
import com.javaDemo.inventory.repository.InventoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class InventoryService {
    private final InventoryRepository inventoryRepo;

    @Autowired
    InventoryService(InventoryRepository invRepo){
        this.inventoryRepo = invRepo;
    }

    public List<InventoryModel> getAllInventory(){
        return this.inventoryRepo.findAll();
    }

    public Optional<InventoryModel> getInventoryById(String id){
        return this.inventoryRepo.findById(id);
    }

    public void addInventory(InventoryModel data){
        this.inventoryRepo.saveAndFlush(data);
    }

    public void deleteInventory(String id){
        this.inventoryRepo.deleteById(id);
    }
}
