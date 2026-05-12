package com.shop.beans;

public class CartItem {
    private int userId;
    private int productId;
    private Product product;
    private int quantity;
    

    public CartItem() {}


    public int getUserId()  { return userId;}

    public int getProductId() { return productId; }

    public Product getProduct() {return product; }

    public int getQuantity() { return quantity;}


    public void setUserId(int userId) { this.userId = userId;}
    
    public void setProductId(int productId) { this.productId = productId; }

    public void setProduct(Product product) { this.product = product;}

    public void setQuantity(int quantity) { this.quantity = quantity; }
    
}
