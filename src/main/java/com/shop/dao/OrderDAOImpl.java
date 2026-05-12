package com.shop.dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import com.shop.beans.CartItem;
import com.shop.beans.Order;
import com.shop.beans.OrderItem;
import com.shop.beans.Product;




public class OrderDAOImpl implements OrderDAO {
    @Override
    public boolean createOrder(Order order, List<CartItem> cartItems) {
        String insert_sql = "INSERT INTO orders (user_id, status) VALUES (?, ?)";
        try (Connection conn = DBConnection.getConnection();

             PreparedStatement i = conn.prepareStatement(insert_sql, PreparedStatement.RETURN_GENERATED_KEYS)) {
            i.setInt(1, order.getUserId());
            i.setString(2, order.getStatus());
            i.executeUpdate();

            ResultSet d = i.getGeneratedKeys();
            if (d.next()) {
                int orderId = d.getInt(1);
                for (CartItem item : cartItems) {
                    String sql_item = "INSERT INTO order_items (order_id, product_id, quantity, price) VALUES (?, ?, ?, ?)";
                    try (PreparedStatement ii = conn.prepareStatement(sql_item)) {
                        ii.setInt(1, orderId);
                        ii.setInt(2, item.getProductId());
                        ii.setInt(3, item.getQuantity());
                        ii.setDouble(4, item.getProduct().getPrice());
                        ii.executeUpdate();
                    }
                }
                return true;
            }
        } 
        catch (SQLException e) {e.printStackTrace(); }
        return false;
    }



    @Override
    public List<Order> getHistory(int userId) {
        List<Order> orders = new ArrayList<>();

        String get_sql = "SELECT o.*, SUM(oi.quantity * oi.price) as total " +
                            "FROM orders o LEFT JOIN order_items oi ON o.id = oi.order_id " +
                            "WHERE o.user_id = ? GROUP BY o.id ORDER BY o.created_at DESC";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement i = conn.prepareStatement(get_sql)) {
            i.setInt(1, userId);
            ResultSet d = i.executeQuery();
            while (d.next()) {
                Order order = new Order();
                order.setId(d.getInt("id"));
                order.setUserId(d.getInt("user_id"));
                order.setOrderTime(d.getTimestamp("created_at"));
                order.setStatus(d.getString("status"));
                order.setTotal(d.getDouble("total"));
                orders.add(order);
            }

        } 
        catch (SQLException e) { e.printStackTrace(); }
        return orders;
    }



    @Override
    public Order getOrderById(int orderId) {
        String get_sql = "SELECT o.*, SUM(oi.quantity * oi.price) as total " +
                     "FROM orders o LEFT JOIN order_items oi ON o.id = oi.order_id " +
                     "WHERE o.id = ? GROUP BY o.id";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement i = conn.prepareStatement(get_sql)) {
            i.setInt(1, orderId);
            ResultSet d = i.executeQuery();
            if (d.next()) {
                Order order = new Order();
                order.setId(d.getInt("id"));
                order.setUserId(d.getInt("user_id"));
                order.setOrderTime(d.getTimestamp("created_at"));
                order.setStatus(d.getString("status"));
                order.setTotal(d.getDouble("total"));
                return order;
            }

        } 
        catch (SQLException e) {  e.printStackTrace();}
        return null;
    }

    @Override
    public List<OrderItem> getOrderItems(int orderId) {
        List<OrderItem> orderItems = new ArrayList<>();
        String get_sql = "SELECT oi.*, p.name, p.description, p.category_id " +
                     "FROM order_items oi JOIN products p ON oi.product_id = p.id WHERE oi.order_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement i = conn.prepareStatement(get_sql)) {
            i.setInt(1, orderId);
            ResultSet d = i.executeQuery();
            while (d.next()) {

                OrderItem item = new OrderItem();
                item.setOrderId(d.getInt("order_id"));
                item.setProductId(d.getInt("product_id"));
                item.setQuantity(d.getInt("quantity"));
                item.setPrice(d.getDouble("price"));
                
                Product product = new Product();
                product.setId(d.getInt("product_id"));
                product.setName(d.getString("name"));
                product.setDescription(d.getString("description"));
                product.setCategoryId(d.getInt("category_id"));
                item.setProduct(product);
                
                orderItems.add(item);
            }
        } 
        catch (SQLException e) { e.printStackTrace(); }
        return orderItems;
    }
}
