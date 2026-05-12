package com.shop.beans;

public class Product {
    private int id;
    private String name;
    private String description;
    private double price;
    private int categoryId;


    public Product() {}

    
    public int getId() { return id; }
    
    public String getName() { return name; }

    public String getDescription() { return description; }
    
    public double getPrice() { return price; }
    
    public int getCategoryId() { return categoryId; }
    

    public void setId(int id) { this.id = id; }

    public void setName(String name) { this.name = name;}

    public void setDescription(String description) { this.description = description;}

    public void setPrice(double price) {  this.price = price; }

    public void setCategoryId(int categoryId) { this.categoryId = categoryId; }

}
