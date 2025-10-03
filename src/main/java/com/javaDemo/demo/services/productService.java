package com.javaDemo.demo.services;

import com.javaDemo.demo.models.productModel;
import com.javaDemo.demo.repository.productRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class productService {

    @Autowired
    private productRepository productRepo;

    public List<productModel> getProducts() {
        return productRepo.findAll();
    }

    public productModel addProduct(productModel data) {
        return productRepo.saveAndFlush(data);
    }

    public void deleteProduct(Integer Id) {
        productRepo.deleteById(Id);
    }

}
