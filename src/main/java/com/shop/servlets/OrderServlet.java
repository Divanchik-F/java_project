package com.shop.servlets;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import com.shop.beans.CartItem;
import com.shop.beans.Order;
import com.shop.beans.User;
import com.shop.dao.CartDAO;
import com.shop.dao.CartDAOImpl;
import com.shop.dao.OrderDAO;
import com.shop.dao.OrderDAOImpl;
import java.io.IOException;
import java.util.List;


@WebServlet("/order/*")

public class OrderServlet extends HttpServlet {
    private OrderDAO orderDAO = new OrderDAOImpl();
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
            case "/create":
                createOrder(get, res, user);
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
                viewHistory(get, res, user);
                break;
            default:
                res.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
    }

    private void createOrder(HttpServletRequest get, HttpServletResponse res, User user) 
    throws IOException {
        List<CartItem> cartItems = cartDAO.getCartItems(user.getId());
        
        if (cartItems.isEmpty()) {
            res.sendRedirect(get.getContextPath() + "/cart?error=empty");
            return;
        }

        Order order = new Order();
        order.setUserId(user.getId());
        order.setStatus("new");

        if (orderDAO.createOrder(order, cartItems)) {
            cartDAO.clearCart(user.getId());
            res.sendRedirect(get.getContextPath() + "/order");
        } else {
            res.sendRedirect(get.getContextPath() + "/cart?error=1");
        }
    }

    private void viewHistory(HttpServletRequest get, HttpServletResponse res, User user) 
    throws ServletException, IOException {
        List<Order> orders = orderDAO.getHistory(user.getId());
        get.setAttribute("orders", orders);
        get.getRequestDispatcher("/orders.jsp").forward(get, res);
    }
}
