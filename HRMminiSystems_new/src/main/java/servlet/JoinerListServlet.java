package servlet;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import bean.Member;
import dao.MemberDAO;


@WebServlet("/JoinerListServlet")
public class JoinerListServlet extends HttpServlet {
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		 
String date = request.getParameter("date"); // : 2025-10-01
String message = request.getParameter("message");

if(date == null || date.isEmpty()) {
	request.setAttribute("message", "日付を入力してください");
	request.getRequestDispatcher("menu.jsp").forward(request, response);
	return;
}
if (message != null) {
	  request.setAttribute("message", message);
	}

        MemberDAO dao = new MemberDAO();
        List<Member> joinerList = dao.findJoinersAfter(date);
        request.setAttribute("joinerList", joinerList);
        request.setAttribute("date", date);
        request.getRequestDispatcher("joinerList.jsp").forward(request, response);
    
    }
	}
