package com.shop.dao;
import java.util.List;
import com.shop.beans.CartItem;


public interface CartDAO {
    List<CartItem> getCartItems(int userId);
    boolean addToCart(CartItem item);
    boolean updateCartItem(int userId, int productId, int quantity);
    boolean removeFromCart(int userId, int productId);
    boolean clearCart(int userId);
}
