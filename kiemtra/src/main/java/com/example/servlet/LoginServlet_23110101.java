package com.example.servlet;

import com.example.model.User_23110101;
import com.example.service.UserService_23110101;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/login")
public class LoginServlet_23110101 extends HttpServlet {
    private UserService_23110101 service = new UserService_23110101();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("/views/common/login.jsp").forward(req, resp);
    }

    @Override
protected void doPost(HttpServletRequest req, HttpServletResponse resp) 
        throws ServletException, IOException {
    String username = req.getParameter("username");
    String password = req.getParameter("password");
    User_23110101 user = service.login(username, password);
    if (user != null) {
        HttpSession session = req.getSession();
        session.setAttribute("user", user);
        resp.sendRedirect(req.getContextPath() + "/home");  // SỬA Ở ĐÂY
    } else {
        req.setAttribute("error", "Sai tên đăng nhập hoặc mật khẩu");
        req.getRequestDispatcher("/views/common/login.jsp").forward(req, resp);
    }
}
}