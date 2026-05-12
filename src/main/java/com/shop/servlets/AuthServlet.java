package com.shop.servlets;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import com.shop.beans.User;
import com.shop.dao.UserDAO;
import com.shop.dao.UserDAOImpl;
import com.shop.util.PasswordUtil;
import java.io.IOException;




@WebServlet("/auth/*")

public class AuthServlet extends HttpServlet {
    private UserDAO userDAO = new UserDAOImpl();


    @Override
    protected void doPost(HttpServletRequest get, HttpServletResponse res) 
    throws ServletException, IOException {
        String action = get.getPathInfo();
        if (action == null) action = "";
        switch (action) {
            case "/register":
                register(get, res);
                break;
            case "/login":
                login(get, res);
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
        switch (action) {
            case "/logout":
                logout(get, res);
                break;
            default:
                res.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
    }


    private void register(HttpServletRequest get, HttpServletResponse res) 
    throws IOException {
        String name = get.getParameter("name");
        String email = get.getParameter("email");
        String password = get.getParameter("password");
        String hashedPassword = PasswordUtil.hashPassword(password);

        User user = new User();
        user.setName(name);
        user.setEmail(email);
        user.setPassword(hashedPassword);
        user.setRole("USER");

        if (userDAO.register(user)) 
            {res.sendRedirect(get.getContextPath() + "/login.jsp");  } 
        else 
            { res.sendRedirect(get.getContextPath() + "/register.jsp?error=1"); }
    }


    private void login(HttpServletRequest get, HttpServletResponse res) 
    throws IOException, ServletException {
        String email = get.getParameter("email");
        String password = get.getParameter("password");

        User user = userDAO.findByEmail(email);
        if (user != null && PasswordUtil.checkPassword(password, user.getPassword())) 
            {
            get.getSession().setAttribute("user", user);
            res.sendRedirect(get.getContextPath() + "/products");
            } 
        else 
            { res.sendRedirect(get.getContextPath() + "/login.jsp?error=1"); }
    }


    private void logout(HttpServletRequest get, HttpServletResponse res) 
    throws IOException {
        get.getSession().invalidate();
        res.sendRedirect(get.getContextPath() + "/login.jsp");
    }
}
