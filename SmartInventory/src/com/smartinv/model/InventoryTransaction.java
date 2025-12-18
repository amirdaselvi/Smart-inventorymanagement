package com.smartinv.model;

import java.time.LocalDateTime;

public class InventoryTransaction {
    private int id;
    private int productId;
    private int changeAmount;
    private String type; 
    private String note;
    private LocalDateTime createdAt;

    public InventoryTransaction() {}

    public InventoryTransaction(int productId, int changeAmount, String type, String note) {
        this.productId = productId;
        this.changeAmount = changeAmount;
        this.type = type;
        this.note = note;
    }

  
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getProductId() { return productId; }
    public void setProductId(int productId) { this.productId = productId; }
    public int getChangeAmount() { return changeAmount; }
    public void setChangeAmount(int changeAmount) { this.changeAmount = changeAmount; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public String getNote() { return note; }
    public void setNote(String note) { this.note = note; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    @Override
    public String toString() {
        return String.format("Txn ID:%d | Prod:%d | %s %+d | At:%s | Note:%s",
                id, productId, type, changeAmount, createdAt, note);
    }
}
//my first git push
