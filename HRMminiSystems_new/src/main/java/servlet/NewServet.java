package servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.MemberDAO;
@WebServlet("/NewServet")
public class NewServet extends HttpServlet {
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		request.setCharacterEncoding("UTF-8");

	    int employeeId = Integer.parseInt(request.getParameter("employee_id"));
	    String name = request.getParameter("name");
	    String department = request.getParameter("department");
	    String hireDate = request.getParameter("hire_date");
	    String address = request.getParameter("address");
	    String email = request.getParameter("email");
	    String phone = request.getParameter("phone");

	    MemberDAO dao = new MemberDAO();
	    dao.insertMember(employeeId, name, department, hireDate, address, email, phone);
	    // 登録完了後、一覧表示へ遷移
	    request.setAttribute("Message", "新規登録されました");
	    request.getRequestDispatcher("ListServlet").forward(request, response);
	    
	    //登録完了後に一覧表示へ遷移
	    //response.sendRedirect("ListServlet？messag=登録完了");
	  }
	}

