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

@WebServlet("/ActiveListServlet")
public class ActiveListServlet extends HttpServlet {
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String date = request.getParameter("date"); // 例: 2025-11-01
		MemberDAO dao = new MemberDAO();
		List<Member> activeList;

		if (date != null && !date.isEmpty()) {
			activeList = dao.findActiveMembersOnDate(date);
		} else {

			activeList = dao.findActiveMembers(); // 全在職者（退職日がnull）
		}

		request.setAttribute("activeList", activeList);
		request.setAttribute("date", date);

		String message = request.getParameter("message");
		if (message != null && !message.isEmpty()) {
			request.setAttribute("message", message);
		}

		request.getRequestDispatcher("activeList.jsp").forward(request, response);
	}
}
