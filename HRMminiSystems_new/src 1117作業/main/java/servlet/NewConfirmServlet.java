package servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class NewConfirmServlet
 */
@WebServlet("/NewConfirmServlet")
public class NewConfirmServlet extends HttpServlet {
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		

request.setCharacterEncoding("UTF-8");

        // 入力値を取得してリクエスト属性にセット
        request.setAttribute("employee_id", request.getParameter("employee_id"));
        request.setAttribute("name", request.getParameter("name"));
        request.setAttribute("department", request.getParameter("department"));
        request.setAttribute("hire_date", request.getParameter("hire_date"));
        request.setAttribute("address", request.getParameter("address"));
        request.setAttribute("email", request.getParameter("email"));
        request.setAttribute("phone", request.getParameter("phone"));

        request.getRequestDispatcher("/newConfirm.jsp").forward(request, response);
    }
}

