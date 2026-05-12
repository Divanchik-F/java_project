package com.shop.beans;

import java.sql.Timestamp;

public class Order {
    private int id;
    private int userId;
    private String status;
    private Timestamp createdAt;
    private double total;


    public Order() {}


    public int getId() { return id; }

    public int getUserId() { return userId; }
    
    public String getStatus() { return status; }

    public Timestamp getOrderTime() { return createdAt;}
    
    public double getTotal() { return total; }
    
    
    public void setId(int id) { this.id = id; }

    public void setUserId(int userId) { this.userId = userId;}

    public void setStatus(String status) {this.status = status; }

    public void setOrderTime(Timestamp orderTime) { this.createdAt = orderTime; }

    public void setTotal(double total) { this.total = total;  }
}
