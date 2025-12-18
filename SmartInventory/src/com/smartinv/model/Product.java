package com.smartinv.model;

public class Product {
    private int id;
    private String sku;
    private String name;
    private String description;
    private double unitPrice;
    private int quantity;
    private int minQuantity;
    private Integer supplierId;

    public Product() {
    	
    }
    

   
    public int getId() 
    {
    	return id;
    }
    public void setId(int id)
    { 
    	this.id = id;
    }
    public String getSku()
    {
    	return sku;
    }
    public void setSku(String sku) 
    {
    	this.sku = sku;
    }
    public String getName()
    { 
    	return name; 
    }
    public void setName(String name) 
    { 
    	this.name = name;
    }
    public String getDescription()
    {
    	return description; 
    }
    public void setDescription(String description)
    {
    	this.description = description;
    }
    public double getUnitPrice() 
    {
    	return unitPrice; 
    }
    public void setUnitPrice(double unitPrice) 
    { 
    	this.unitPrice = unitPrice; 
    }
    public int getQuantity()
    {
    	return quantity;
    }
    public void setQuantity(int quantity) 
    { 
    	this.quantity = quantity;
    }
    public int getMinQuantity() 
    {
    	return minQuantity;
    }
    public void setMinQuantity(int minQuantity) 
    {
    	this.minQuantity = minQuantity; 
    }
    public Integer getSupplierId() 
    {
    	return supplierId;
    }
    public void setSupplierId(Integer supplierId)
    {
    	this.supplierId = supplierId;
    }

    @Override
    public String toString() {
        return String.format("ID:%d | SKU:%s | Name:%s | Qty:%d | Price:%.2f | Min:%d",
                id, sku, name, quantity, unitPrice, minQuantity);
    }
}
//my first git push
