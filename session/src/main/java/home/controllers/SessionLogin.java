package home.controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/login")
public class SessionLogin extends HttpServlet {
	private static final long serialVersionUID = 1L;

	@Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html; charset=UTF-8");
        resp.setCharacterEncoding("UTF-8");

        HttpSession session = req.getSession(false);
        if (session != null && session.getAttribute("name") != null) {
            resp.sendRedirect("/displaySession");
        } else {
            resp.sendRedirect("/loginForm");
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html; charset=UTF-8");
        resp.setCharacterEncoding("UTF-8");

        String username = req.getParameter("username");
        String password = req.getParameter("password");

        try (PrintWriter out = resp.getWriter()) {
            out.println("<!DOCTYPE html>");
            out.println("<html><head><title>Login Result</title></head><body>");

            if ("viet".equals(username) && "12345".equals(password)) {
                HttpSession session = req.getSession();
                session.setAttribute("name", username);
                session.setMaxInactiveInterval(30);
                out.println("<h2>Chào mừng bạn, " + username + "</h2>");
                out.println("<a href=\"/displaySession\">Xem trang quản lý</a>");
            } else {
                out.println("<h2>Tài khoản hoặc mật khẩu không chính xác</h2>");
                out.println("<a href=\"/loginForm\"> Quay lại đăng nhập</a>");
            }
            out.println("</body></html>");
        }
    }
}