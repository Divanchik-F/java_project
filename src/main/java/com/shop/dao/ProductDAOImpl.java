package com.shop.dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import com.shop.beans.Product;



public class ProductDAOImpl implements ProductDAO {
    @Override
    public List<Product> getAllProducts() {
        List<Product> products = new ArrayList<>();
        String get_sql = "SELECT * FROM products";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement i = conn.prepareStatement(get_sql);
             ResultSet d = i.executeQuery()) {
            while (d.next()) {
                Product product = new Product();
                product.setId(d.getInt("id"));
                product.setName(d.getString("name"));
                product.setDescription(d.getString("description"));
                product.setPrice(d.getDouble("price"));
                product.setCategoryId(d.getInt("category_id"));
                products.add(product);
            }
        } 
        
        catch (SQLException e) { e.printStackTrace(); }
        return products;
    }

    @Override
    public List<Product> getProductsByCategoryId(int categoryId) {
        List<Product> products = new ArrayList<>();
        String get_sql = "SELECT * FROM products WHERE category_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement i = conn.prepareStatement(get_sql)) {
            i.setInt(1, categoryId);
            ResultSet d = i.executeQuery();
            
            while (d.next()) {
                Product product = new Product();
                product.setId(d.getInt("id"));
                product.setName(d.getString("name"));
                product.setDescription(d.getString("description"));
                product.setPrice(d.getDouble("price"));
                product.setCategoryId(d.getInt("category_id"));
                products.add(product);
            }
        }

        catch (SQLException e) { e.printStackTrace(); }
        return products;
    }

    @Override
    public Product getProductById(int productId) {
        String get_sql = "SELECT * FROM products WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement i = conn.prepareStatement(get_sql)) {
            i.setInt(1, productId);
            ResultSet d = i.executeQuery();

            if (d.next()) {
                Product product = new Product();
                product.setId(d.getInt("id"));
                product.setName(d.getString("name"));
                product.setDescription(d.getString("description"));
                product.setPrice(d.getDouble("price"));
                product.setCategoryId(d.getInt("category_id"));
                return product;
            }
        } 
        
        catch (SQLException e) { e.printStackTrace(); }
        return null;
    }
}
