package com.javaDemo.inventory.service;

import com.javaDemo.inventory.Models.OrderModel;
import com.javaDemo.inventory.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class OrderService {
    final private OrderRepository  orderRepoRef;

    @Autowired
    OrderService(OrderRepository orderRepo){
        this.orderRepoRef = orderRepo;
    }

    public List<OrderModel> getAllOrder(){
        return this.orderRepoRef.findAll();
    }

    public Optional<OrderModel> getOrderById(String id){
        return this.orderRepoRef.findById(id);
    }

    public OrderModel addOrder(OrderModel order) {
        return this.orderRepoRef.save(order);
    }

    public void deleteOrder(String id) {
        this.orderRepoRef.deleteById(id);
    }





}
