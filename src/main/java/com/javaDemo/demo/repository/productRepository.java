package com.javaDemo.demo.repository;

import com.javaDemo.demo.models.productModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface productRepository extends JpaRepository<productModel, Integer> {
    // here nothing to do since the JPA repository have the CURD methods we simply inherit those methods
    // controller -> service -> repository -> model -> database  ( this is agenda of the implementation)
}
