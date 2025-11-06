package servlet;

import java.io.IOException;
import java.time.LocalDate;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.MemberDAO;

@WebServlet("/NewServlet")
public class NewServlet extends HttpServlet {
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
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
	    // 登録完了後、一覧表示へ遷移
	    //今日の日付を取得
	    String today = LocalDate.now().toString(); //  2025-11-04
	    //登録処理が成功したら日付とメッセージをパラメータにして一覧表示へリダイレクト
	    response.sendRedirect("JoinerListServlet?message=登録完了&date=" + today);
	    //String message = URLEncoder.encode("登録完了しました", "UTF-8");
	    //response.sendRedirect(request.getContextPath() + "/JoinerListServlet?date=" + today + "&message="+ message);
	    //response.sendRedirect("ListServlet?message=登録完了");

	  }
	}
