package servlet;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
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
		

		//try {
			//登録処理
		int employeeId = Integer.parseInt(request.getParameter("employee_id"));
		String name = request.getParameter("name");
		String department = request.getParameter("department");
		String hireDate = request.getParameter("hire_date");
		String address = request.getParameter("address");
		String email = request.getParameter("email");
		String phone = request.getParameter("phone");

		MemberDAO dao = new MemberDAO();
		dao.insertMember(employeeId, name, department, hireDate, address, email, phone);
		//if (dao.existsByEmployeeId(employeeId)) {
		//    request.setAttribute("error", "この社員番号は既に登録されています。");
		//    request.getRequestDispatcher("new.jsp").forward(request, response);
		//    return;
		//}
		dao.insertMember(employeeId, name, department, hireDate, address, email, phone);
		// 登録情報を確認画面に渡す
		request.setAttribute("employeeId", employeeId);
		request.setAttribute("name", name);
		request.setAttribute("department", department);
		request.setAttribute("hireDate", hireDate);
		request.setAttribute("address", address);
		request.setAttribute("email", email);
		request.setAttribute("phone", phone);

		request.setAttribute("message", "新規登録完了");
		RequestDispatcher dp = request.getRequestDispatcher("newConfirm.jsp");
		dp.forward(request, response);
	
		/*} catch (NumberFormatException e) {
			//社員番号が数値でない場合のエラーハンドリング
	    request.setAttribute("error", "社員番号の形式が正しくありません");
	    RequestDispatcher dp=request.getRequestDispatcher("/new.jsp");
	    dp.forward(request, response);
		}*/
}
}