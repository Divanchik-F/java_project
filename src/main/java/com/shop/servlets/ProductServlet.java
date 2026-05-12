package com.shop.servlets;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import com.shop.beans.Category;
import com.shop.beans.Product;
import com.shop.dao.CategoryDAO;
import com.shop.dao.CategoryDAOImpl;
import com.shop.dao.ProductDAO;
import com.shop.dao.ProductDAOImpl;
import java.io.IOException;
import java.util.List;



@WebServlet("/products/*")

public class ProductServlet extends HttpServlet {
    private ProductDAO productDAO = new ProductDAOImpl();
    private CategoryDAO categoryDAO = new CategoryDAOImpl();

    @Override
    protected void doGet(HttpServletRequest get, HttpServletResponse res) 
    throws ServletException, IOException {
        String action = get.getPathInfo();
        if (action == null) action = "";

        switch (action) {
            case "":
                listProducts(get, res);
                break;
            case "/category":
                productsByCategory(get, res);
                break;
            case "/details":
                showProductDetails(get, res);
                break;
            default:
                res.sendError(HttpServletResponse.SC_NOT_FOUND);
       
            }
    }


    private void listProducts(HttpServletRequest get, HttpServletResponse res) 
    throws ServletException, IOException {
        List<Product> products = productDAO.getAllProducts();
        List<Category> categories = categoryDAO.getAllCategories();
        get.setAttribute("products", products);
        get.setAttribute("categories", categories);
        get.getRequestDispatcher("/products.jsp").forward(get, res);

    }


    private void productsByCategory(HttpServletRequest get, HttpServletResponse res) 
    throws ServletException, IOException {
        int categoryId = Integer.parseInt(get.getParameter("categoryId"));
        List<Product> products = productDAO.getProductsByCategoryId(categoryId);
        List<Category> categories = categoryDAO.getAllCategories();
        get.setAttribute("products", products);
        get.setAttribute("categories", categories);
        get.getRequestDispatcher("/products.jsp").forward(get, res);
    }

    private void showProductDetails(HttpServletRequest get, HttpServletResponse res) 
    throws ServletException, IOException {
        int productId = Integer.parseInt(get.getParameter("id"));
        Product product = productDAO.getProductById(productId);
        get.setAttribute("product", product);
        get.getRequestDispatcher("/product-details.jsp").forward(get, res);
    }
}
