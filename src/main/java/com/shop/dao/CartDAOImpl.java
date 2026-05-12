package com.shop.dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import com.shop.beans.CartItem;
import com.shop.beans.Product;

public class CartDAOImpl implements CartDAO {
    
    @Override
    public List<CartItem> getCartItems(int userId) {
        List<CartItem> cartItems = new ArrayList<>();
        String get_sql = "SELECT carts.*, p.name, p.description, p.price, p.category_id " +
                     "FROM carts JOIN products p ON carts.product_id = p.id WHERE carts.user_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement i = conn.prepareStatement(get_sql)) {
            i.setInt(1, userId);
            ResultSet d = i.executeQuery();
            while (d.next()) {
                CartItem item = new CartItem();
                item.setUserId(d.getInt("user_id"));
                item.setProductId(d.getInt("product_id"));
                item.setQuantity(d.getInt("quantity"));
                
                Product product = new Product();
                product.setId(d.getInt("product_id"));
                product.setName(d.getString("name"));
                product.setDescription(d.getString("description"));
                product.setPrice(d.getDouble("price"));
                product.setCategoryId(d.getInt("category_id"));
                item.setProduct(product);
            
                cartItems.add(item);
            }
        } 
        catch (SQLException e) { e.printStackTrace(); }
        return cartItems;
    }

    
    @Override
    public boolean addToCart(CartItem item) {
        String check_sql = "SELECT quantity FROM carts WHERE user_id = ? AND product_id = ?";
        String insert_sql = "INSERT INTO carts (user_id, product_id, quantity) VALUES (?, ?, ?)";
        String update_sql = "UPDATE carts SET quantity = quantity + ? WHERE user_id = ? AND product_id = ?";
        
        try (Connection conn = DBConnection.getConnection()) {
            PreparedStatement check = conn.prepareStatement(check_sql);
            check.setInt(1, item.getUserId());
            check.setInt(2, item.getProductId());
            ResultSet d = check.executeQuery();
            
            if (d.next()) {
                PreparedStatement update = conn.prepareStatement(update_sql);
                update.setInt(1, item.getQuantity());
                update.setInt(2, item.getUserId());
                update.setInt(3, item.getProductId());
                update.executeUpdate();
            } else {

                PreparedStatement insert = conn.prepareStatement(insert_sql);
                insert.setInt(1, item.getUserId());
                insert.setInt(2, item.getProductId());
                insert.setInt(3, item.getQuantity());
                insert.executeUpdate();
            }

            return true;  
        } 
        catch (SQLException e) {e.printStackTrace(); return false;}
    }

    @Override
    public boolean updateCartItem(int userId, int productId, int quantity) {
        String update_sql = "UPDATE carts SET quantity = ? WHERE user_id = ? AND product_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement i = conn.prepareStatement(update_sql)) {
            i.setInt(1, quantity);
            i.setInt(2, userId);
            i.setInt(3, productId);
            i.executeUpdate();
            return true;
        } 
        catch (SQLException e) {e.printStackTrace();  return false;}
    }

    @Override
    public boolean removeFromCart(int userId, int productId) {
        String remove_sql = "DELETE FROM carts WHERE user_id = ? AND product_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement i = conn.prepareStatement(remove_sql)) {
            i.setInt(1, userId);
            i.setInt(2, productId);
            i.executeUpdate();
            return true;
        } 
        catch (SQLException e) {e.printStackTrace(); return false;}
    }

   
    @Override
    public boolean clearCart(int userId) {
        String sql = "DELETE FROM carts WHERE user_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement i = conn.prepareStatement(sql)) {
            i.setInt(1, userId);
            i.executeUpdate();
            return true;
        } 
        catch (SQLException e) {e.printStackTrace();  return false; }
    }
}
