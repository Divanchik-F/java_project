package com.shop.servlets;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import com.shop.beans.CartItem;
import com.shop.beans.User;
import com.shop.dao.CartDAO;
import com.shop.dao.CartDAOImpl;
import java.io.IOException;
import java.util.List;




@WebServlet("/cart/*")

public class CartServlet extends HttpServlet {
    private CartDAO cartDAO = new CartDAOImpl();

    @Override
    protected void doPost(HttpServletRequest get, HttpServletResponse res) 
    throws ServletException, IOException {
        String action = get.getPathInfo();
        if (action == null) action = "";

        User user = (User) get.getSession().getAttribute("user");
        if (user == null) {
            res.sendRedirect(get.getContextPath() + "/login.jsp");
            return;
        }

        switch (action) {
            case "/add":
                addItemToCart(get, res, user);
                break;
            case "/remove":
                removeItemFromCart(get, res, user);
                break;
            default:
                res.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
    }

    @Override
    protected void doGet(HttpServletRequest get, HttpServletResponse res) 
    throws ServletException, IOException {
        String action = get.getPathInfo();
        if (action == null) action = "";

        User user = (User) get.getSession().getAttribute("user");
        if (user == null) {
            res.sendRedirect(get.getContextPath() + "/login.jsp");
            return;
        }

        switch (action) {
            case "":
                viewCart(get, res, user);
                break;
            default:
                res.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
    }

    private void addItemToCart(HttpServletRequest get, HttpServletResponse res, User user) 
    throws IOException {
        int productId = Integer.parseInt(get.getParameter("productId"));
        int quantity = Integer.parseInt(get.getParameter("quantity"));

        CartItem item = new CartItem();
        item.setUserId(user.getId());
        item.setProductId(productId);
        item.setQuantity(quantity);

        if (cartDAO.addToCart(item)) {
            res.sendRedirect(get.getContextPath() + "/cart");
        } else {
            res.sendRedirect(get.getContextPath() + "/products?error=1");
        }
    }

    private void removeItemFromCart(HttpServletRequest get, HttpServletResponse res, User user) 
    throws IOException {
        int productId = Integer.parseInt(get.getParameter("productId"));

        if (cartDAO.removeFromCart(user.getId(), productId)) {
            res.sendRedirect(get.getContextPath() + "/cart");
        } else {
            res.sendRedirect(get.getContextPath() + "/cart?error=1");
        }
    }

    private void viewCart(HttpServletRequest get, HttpServletResponse res, User user) 
    throws ServletException, IOException {
        List<CartItem> cartItems = cartDAO.getCartItems(user.getId());
        double total = 0;
        for (CartItem item : cartItems) {
            total += item.getProduct().getPrice() * item.getQuantity();
        }
        get.setAttribute("cartItems", cartItems);
        get.setAttribute("total", total);
        get.getRequestDispatcher("/cart.jsp").forward(get, res);
    }
}
