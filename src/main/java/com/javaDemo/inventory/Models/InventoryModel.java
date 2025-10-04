package com.javaDemo.inventory.Models;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.LocalDate;

@Entity
@Table(name="inventory_details")
public class InventoryModel {
    @Id
    @Column(name ="product_id")
    private String productId;

    @Column(name="supplier_id")
    private String supplierId;

    @Column(name="available_stock")
    private String availableStock;

    @Column(name="price_per_item")
    private String perItemPrice;

    @Column(name="stocks_sold")
    private String stockSold;


    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    public String getSupplierId() {
        return supplierId;
    }

    public void setSupplierId(String supplierId) {
        this.supplierId = supplierId;
    }

    public String getAvailableStock() {
        return availableStock;
    }

    public void setAvailableStock(String availableStock) {
        this.availableStock = availableStock;
    }

    public String getPerItemPrice() {
        return perItemPrice;
    }

    public void setPerItemPrice(String perItemPrice) {
        this.perItemPrice = perItemPrice;
    }

    public String getStockSold() {
        return stockSold;
    }

    public void setStockSold(String stockSold) {
        this.stockSold = stockSold;
    }
}
