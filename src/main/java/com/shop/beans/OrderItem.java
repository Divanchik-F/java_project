package com.shop.beans;

public class OrderItem {
    private int orderId;
    private int productId;
    private Product product;
    private int quantity;
    private double price;
    

    public OrderItem() {}

    
    public int getOrderId() { return orderId;   }

    public int getProductId() { return productId;  }

    public Product getProduct() { return product; }

    public int getQuantity() { return quantity; }

    public double getPrice() { return price; }
    
    

    public void setOrderId(int orderId) { this.orderId = orderId; }
    
    public void setProductId(int productId) { this.productId = productId; }

    public void setProduct(Product product) { this.product = product; }
    
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public void setPrice(double price) { this.price = price; }

}
