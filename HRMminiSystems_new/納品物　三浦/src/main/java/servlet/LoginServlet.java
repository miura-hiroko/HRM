package servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import bean.User;
import dao.UserDAO;
import util.PasswordUtil;


@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		//リクエストで受信した文字をUTF-8文字コードで受信
		request.setCharacterEncoding("UTF-8");
		//login.jspのパラメータを受け取る
		String username = request.getParameter("username");
		String password = request.getParameter("password"); 
		//ユーザー検索
		UserDAO dao = new UserDAO();
		User user = dao.findByUsername(username);
		// 入力チェック（任意）
		//if (username == null || password == null || username.isEmpty() || password.isEmpty()) {
		//request.setAttribute("error", "ユーザー名とパスワードを入力してください");
		//request.getRequestDispatcher("login.jsp").forward(request, response);
		//return;
		//}
		
		//パスワード照合
		if (user != null && PasswordUtil.verify(password, user.getPassword())) {
		//セッション固定攻撃対策：古いセッションを無効化
		//request.getSession().invalidate();
		//新しいセッションを作成
		HttpSession session = request.getSession(true);
		session.setAttribute("user", user);
		session.setAttribute("role", user.getRole());
		//絶対パスでmenu.jspにリダイレクト
		response.sendRedirect(request.getContextPath() +"/menu.jsp");
		 } else {
		//ログイン失敗
		request.setAttribute("error", "ログインに失敗しました");
		request.getRequestDispatcher("login.jsp").forward(request, response);
		    }
	}

}
