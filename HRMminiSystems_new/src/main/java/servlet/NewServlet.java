package servlet;

import java.io.IOException;
import java.sql.Date;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import bean.Member;
import dao.MemberDAO;

@WebServlet("/NewServlet")
public class NewServlet extends HttpServlet {
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		request.setCharacterEncoding("UTF-8");
		//入力値を取得
		int employeeId = Integer.parseInt(request.getParameter("employee_id"));
		String name = request.getParameter("name");
		String department = request.getParameter("department");
		String hireDate = request.getParameter("hire_date");
		String address = request.getParameter("address");
		String email = request.getParameter("email");
		String phone = request.getParameter("phone");

		MemberDAO dao = new MemberDAO();
		int result = 0;
		try {
			result = dao.insertMember(employeeId, name, department, hireDate, address, email, phone);
		} catch (Exception e) {
			e.printStackTrace();
		}

		if (result > 0) {
			//確認画面に表示するためにMemberオブジェクトを作成
			Member member = new Member();
			member.setEmployeeId(employeeId);
			member.setName(name);
			member.setDepartment(department);
			member.setHireDate(Date.valueOf(hireDate));//String 変換
			member.setAddress(address);
			member.setEmail(email);
			member.setPhone(phone);

			request.setAttribute("member", member);
			//request.setAttribute("actionType", "new");
			request.setAttribute("message", "登録が完了しました");
			request.getRequestDispatcher("newresult.jsp").forward(request, response);
			
		} else {
			request.setAttribute("error", "登録に失敗しました");
			
			request.getRequestDispatcher("new.jsp").forward(request, response);
		}
	}
}
