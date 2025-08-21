package home.controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/displaySession")
public class SessionDisp extends HttpServlet {
	private static final long serialVersionUID = 1L;

	@Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // Set response content type and character encoding
        resp.setContentType("text/html; charset=UTF-8");
        resp.setCharacterEncoding("UTF-8");

        HttpSession session = req.getSession(false);
        try (PrintWriter out = resp.getWriter()) {
            out.println("<!DOCTYPE html>");
            out.println("<html><head><title>Session Info</title></head><body>");

            if (session != null && (session.getAttribute("ten") != null || session.getAttribute("name") != null)) {
                String ten = (String) session.getAttribute("ten");
                Integer tuoi = (Integer) session.getAttribute("tuoi");
                String name = (String) session.getAttribute("name");

                if (ten != null && tuoi != null) {
                    out.println("<h2>Xin chào bạn: " + ten + ", tuổi: " + tuoi + "</h2>");
                } else if (name != null) {
                    out.println("<h2>Chào bạn, " + name + " đến với trang quản lý tài khoản</h2>");
                }
                out.println("<a href=\"/logout\">Đăng xuất</a>");
                out.println("<br><a href=\"/createSession\">Tạo session mới</a>");
            } else {
                out.println("<h2>Session không tồn tại hoặc đã hết hạn</h2>");
                out.println("<a href=\"/loginForm\">Đăng nhập</a>");
            }
            out.println("</body></html>");
        }
    }
}