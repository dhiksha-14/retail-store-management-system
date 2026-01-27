package com.examly.springapp.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class StockEntry {
   
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long stockEntryId;
    private int quantity;
    private String product;
    private String warehouse;

    public StockEntry() {
    }
    public StockEntry(Long stockEntryId, int quantity, String product, String warehouse) {
        this.stockEntryId = stockEntryId;
        this.quantity = quantity;
        this.product = product;
        this.warehouse = warehouse;
    }
    public Long getStockEntryId() {
        return stockEntryId;
    }
    public void setStockEntryId(Long stockEntryId) {
        this.stockEntryId = stockEntryId;
    }
    public Integer getQuantity() {
        return quantity;
    }
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
    public String getProduct() {
        return product;
    }
    public void setProduct(String product) {
        this.product = product;
    }
    public String getWarehouse() {
        return warehouse;
    }
    public void setWarehouse(String warehouse) {
        this.warehouse = warehouse;
    }

    
}
