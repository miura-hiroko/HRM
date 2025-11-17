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
		
		
		//if (dateParam == null || dateParam.isEmpty()) {
       //     request.setAttribute("error", "退職日を指定してください。");
        //    request.getRequestDispatcher("retiredList.jsp").forward(request, response);
       //     return;
       // }
		String date = request.getParameter("date"); // : 2025-10-01
		String message = request.getParameter("message");
		
		 if(message !=null && !message.isEmpty()) {
	        	request.setAttribute("message", message);
	        }

		MemberDAO dao = new MemberDAO();
        List<Member> retiredList;

if (date != null && !date.isEmpty()) {
            retiredList = dao.findRetiredMembersAfter(date);
        } else {
            retiredList = dao.findRetiredMembers(); // 全退職者
        }
      
       
        request.setAttribute("retiredList", retiredList);
        request.getRequestDispatcher("retiredList.jsp").forward(request, response);
    }
}
