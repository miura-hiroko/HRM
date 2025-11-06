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

@WebServlet("/ListServlet")
public class ListServlet extends HttpServlet {
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		MemberDAO dao = new MemberDAO();
		
		//パラメータ空日付を取得
		String dateParam= request.getParameter("date");
		
		List<Member> memberList;
		if(dateParam !=null && !dateParam.isEmpty()) {
			//指定日付で絞込（DAOにメソッド追加）
			memberList=dao.findByDate(dateParam);
		}else {
			//全件取得
			memberList= dao.findAll();
		
		}
		//メッセージ処理（キーと値を正しく設定）
		String message = request.getParameter("message");
		if (message != null && !message.isEmpty()) {
			request.setAttribute("message", message);
		}
		request.setAttribute("memberList", memberList);
		request.getRequestDispatcher("list.jsp").forward(request, response);
	}
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}
}