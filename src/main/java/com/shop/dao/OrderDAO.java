package com.shop.dao;
import java.util.List;
import com.shop.beans.CartItem;
import com.shop.beans.Order;
import com.shop.beans.OrderItem;



public interface OrderDAO {

    List<OrderItem> getOrderItems(int orderId);
    Order getOrderById(int orderId);
    boolean createOrder(Order order, List<CartItem> cartItems);
    List<Order> getHistory(int userId);
    
}
