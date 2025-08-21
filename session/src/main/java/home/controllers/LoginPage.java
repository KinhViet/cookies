package home.controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/loginForm")
public class LoginPage extends HttpServlet {
	private static final long serialVersionUID = 1L;

	@Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // Set response content type and character encoding
        resp.setContentType("text/html; charset=UTF-8");
        resp.setCharacterEncoding("UTF-8");

        // Generate HTML login form
        try (PrintWriter out = resp.getWriter()) {
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("    <title>Login Page</title>");
            out.println("    <meta charset=\"UTF-8\">");
            out.println("</head>");
            out.println("<body>");
            out.println("    <h2>Đăng nhập</h2>");
            out.println("    <form action=\"/login\" method=\"post\">");
            out.println("        <label>UserName:</label><input type=\"text\" name=\"username\"><br><br>");
            out.println("        <label>Password:</label><input type=\"password\" name=\"password\"><br><br>");
            out.println("        <input type=\"submit\" value=\"Login\">");
            out.println("    </form>");
            out.println("</body>");
            out.println("</html>");
        }
    }
}