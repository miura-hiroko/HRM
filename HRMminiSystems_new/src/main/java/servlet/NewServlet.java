package servlet;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.MemberDAO;

@WebServlet("/NewServlet")
public class NewServlet extends HttpServlet {
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		request.setCharacterEncoding("UTF-8");

		int employeeId = Integer.parseInt(request.getParameter("employee_id"));
		String name = request.getParameter("name");
		String department = request.getParameter("department");
		String hireDate = request.getParameter("hire_date");
		String address = request.getParameter("address");
		String email = request.getParameter("email");
		String phone = request.getParameter("phone");

		MemberDAO dao = new MemberDAO();
		String message;
		try {
			int result =dao.insertMember(employeeId, name, department, hireDate, address, email, phone);
			if (result > 0) {
		        message = "新規登録完了しました";
		    } else {
		        message = "登録できませんでした：不明な理由で登録されませんでした";
		    }
		} catch (SQLException e) {
			// MySQLのユニークキー違反を判定
			if ("23000".equals(e.getSQLState())) {
				message = "登録できませんでした：電話番号またはメールが既に登録されています";
			} else {
				message = "登録できませんでした：システムエラー";
			}
		}
		 // sendRedirectでメッセージを渡す
        response.sendRedirect("ListServlet?message=" + java.net.URLEncoder.encode(message, "UTF-8"));

		// 登録完了後、一覧表示へ遷移
		//request.setAttribute("Message", "新規登録されました");
		//request.getRequestDispatcher("list.jsp").forward(request, response);
	}
}
