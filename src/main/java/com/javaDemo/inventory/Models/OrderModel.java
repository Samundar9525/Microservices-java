package com.javaDemo.inventory.Models;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.LocalDate;

@Entity
@Table(name="order_details")
public class OrderModel {

    @Id
    @Column(name ="order_id")
    private String orderId;

    @Column(name="product_id",nullable = false)
    private String productId;

    @Column(name="user_id",nullable = false)
    private String userId;

    @Column(name="quantity",nullable = false)
    private Integer quantity;

    @Column(name="date",nullable = false)
    private LocalDate purchaseDate;

    @Column(name="amount",nullable = false)
    private Integer amount;


    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public Integer getAmount() {
        return amount;
    }

    public void setAmount(Integer amount) {
        this.amount = amount;
    }

    public LocalDate getPurchaseDate() {
        return purchaseDate;
    }

    public void setPurchaseDate(LocalDate purchaseDate) {
        this.purchaseDate = purchaseDate;
    }
}
