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

@WebServlet("/RetiredListServlet")
public class RetiredListServlet extends HttpServlet {
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		//String date = request.getParameter("date");

		MemberDAO dao = new MemberDAO();
        List<Member> retiredList = dao.findRetiredMembers();
        
        String message = request.getParameter("message");
        if(message !=null && !message.isEmpty()) {
        	request.setAttribute("message", message);
        }

        request.setAttribute("retiredList", retiredList);
        request.getRequestDispatcher("retiredList.jsp").forward(request, response);
    }
}
