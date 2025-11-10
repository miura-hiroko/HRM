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
		 MemberDAO dao = new MemberDAO();
		//daoのメソッド追加 、new dao の記述
String dateParam = request.getParameter("date");// : 2025-10-01
List<Member> memberList;
if(dateParam != null && !dateParam.isEmpty()) {
	memberList = dao.findByDate(dateParam); // DAOで日付絞り込み
} else {
	memberList= dao.findJoinersByDate(dateParam);
}
	// メッセージ処理
    String message = request.getParameter("message");
    if (message != null && !message.isEmpty()) {
        request.setAttribute("message", message);
    }
    request.setAttribute("memberList", memberList);
    request.getRequestDispatcher("joinerList.jsp").forward(request, response);
}

}