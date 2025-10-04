package com.javaDemo.inventory.controller;

import com.javaDemo.inventory.Models.InventoryModel;
import com.javaDemo.inventory.service.InventoryService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Tag(name="Inventory")
public class Inventory {
    private final InventoryService service;
   @Autowired
   public Inventory(InventoryService invService){
        this.service = invService;
   }

    @GetMapping("/inventory")
    public List<InventoryModel> getAllInvetory() {
       return this.service.getAllInventory();
    }

    @GetMapping("/inventory/{id}")
    public void getInventoryById(@PathVariable String id){
        this.service.getInventoryById(id);
    }

    @PostMapping("/inventory")
    public void addInventory(@RequestBody InventoryModel data){
       this.service.addInventory(data);
    }

    @DeleteMapping("/inventory/{id}")
    public void deleteInventory(@PathVariable String id){
        this.service.deleteInventory(id);
    }

}
