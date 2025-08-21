package home.controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/createSession")
public class SessionCreate extends HttpServlet {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // Set response content type and character encoding
        resp.setContentType("text/html; charset=UTF-8");
        resp.setCharacterEncoding("UTF-8");

        // Create / get session
        HttpSession session = req.getSession();
        // session attributes
        session.setAttribute("ten", "Van Viet");
        session.setAttribute("tuoi", 18);
        // Session timeout: 30 seconds
        session.setMaxInactiveInterval(30);

        // response
        try (PrintWriter out = resp.getWriter()) {
            out.println("<!DOCTYPE html>");
            out.println("<html><head><title>Session Created</title></head><body>");
            out.println("<h2>Xin chào bạn, session đã được tạo</h2>");
            out.println("<a href=\"/login\">Xem thông tin session</a>");
            out.println("</body></html>");
        }
    }
}