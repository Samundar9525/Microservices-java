package com.javaDemo.demo.controller;

import com.javaDemo.demo.models.productModel;
import com.javaDemo.demo.services.productService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@Tag(name = "Products", description = "Endpoints for product")
public class productController {
    private final productService productService;

    @Autowired
    productController(productService productservice) {
        this.productService = productservice;
    }

    @GetMapping("/products")
    public List<productModel> getProducts() {
        return this.productService.getProducts();
    }

    @PostMapping("/products")
    public productModel addProduct(@RequestBody productModel data) {
        return this.productService.addProduct(data);
    }

    @DeleteMapping("/products/{id}")
    public void deleteProduct(@PathVariable Integer id) {
        productService.deleteProduct(id);
    }
}
