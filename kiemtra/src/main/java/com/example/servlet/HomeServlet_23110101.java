package com.example.servlet;

import com.example.model.Category_23110101;
import com.example.service.CategoryService_23110101;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/home")
public class HomeServlet_23110101 extends HttpServlet {
    private CategoryService_23110101 categoryService = new CategoryService_23110101();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        List<Category_23110101> categories = categoryService.findAll();
        req.setAttribute("categories", categories);
        req.getRequestDispatcher("/views/user/home.jsp").forward(req, resp);
    }
}