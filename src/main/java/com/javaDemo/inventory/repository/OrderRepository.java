package com.javaDemo.inventory.repository;

import com.javaDemo.inventory.Models.OrderModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<OrderModel,String> {
}
