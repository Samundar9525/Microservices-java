package com.javaDemo.inventory.controller;

import com.javaDemo.inventory.Models.OrderModel;
import com.javaDemo.inventory.service.OrderService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@Tag(name="Order")

public class Orders {
    private final OrderService  orderServices;

    @Autowired
    Orders(OrderService ordService){
        this.orderServices = ordService;
    }

    @GetMapping("/Orders")
    public List<OrderModel> getOrders(){
        return this.orderServices.getAllOrder();
    }


    @GetMapping("/Orders/{orderId}")
    public Optional<OrderModel> getOrderById(@PathVariable String orderId){
        return this.orderServices.getOrderById(orderId);
    }

    @PostMapping("/Orders")
    public OrderModel addOrder(@RequestBody OrderModel data){
        return this.orderServices.addOrder(data);
    }

    @DeleteMapping("/Orders/{orderId}")
    public void deleteOrderById(@PathVariable String orderId){
        this.orderServices.deleteOrder(orderId);
    }

}
