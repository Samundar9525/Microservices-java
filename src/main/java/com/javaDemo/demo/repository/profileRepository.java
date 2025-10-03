package com.javaDemo.demo.repository;

import com.javaDemo.demo.models.userProfileModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface profileRepository extends JpaRepository<userProfileModel, Integer> {
// here nothing to do since the JPA repository have the CURD methods we simply inherit those methods
// controller -> service -> repository -> model -> database  ( this is agenda of the implementation)
}


