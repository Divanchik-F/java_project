package com.shop.dao;
import java.util.List;
import com.shop.beans.Product;



public interface ProductDAO {

    Product getProductById(int productId);
    List<Product> getAllProducts();
    List<Product> getProductsByCategoryId(int categoryId);
    
}
