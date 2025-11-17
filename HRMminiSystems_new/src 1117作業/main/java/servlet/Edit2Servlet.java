package servlet;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import bean.Member;
import dao.MemberDAO;
import dao.UserDAO;

@WebServlet("/EditServlet")
public class EditServlet extends HttpServlet {

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		request.setCharacterEncoding("UTF-8");
		String action = request.getParameter("action");
		String role = (String) request.getSession().getAttribute("role");
		//管理者かどうか
		if (!"admin".equals(role)) {
			response.sendRedirect("menu.jsp");
			return;
		}

		switch (action) {
		case "select": //選択　（検索）
			handleSelect(request, response);
			break;
		case "search": //検索
			handleSearch(request, response);
			break;
		case "update": //更新
			handleUpdate(request, response);
			break;
		case "retire": //退職
			handleRetire(request, response);
			break;
		case "retireForm":
		    handleRetireForm(request, response);
		    break;

		case "new": //新規登録？
			handleNew(request, response);
			break;
		default:
			response.sendRedirect("menu.jsp");
		}
	}
	
	
	//選択
		private void handleSelect(HttpServletRequest request, HttpServletResponse response)
				throws ServletException, IOException {
			String selectedId= request.getParameter("selectedId");
			int id = Integer.parseInt(selectedId);
			System.out.println("選択されたID: " + id);

			MemberDAO dao = new MemberDAO();
			Member member = (Member) dao.findById(id);
			request.setAttribute("member", member);
			request.getRequestDispatcher("edit.jsp").forward(request, response);
		}
	//検索　
		private void handleSearch(HttpServletRequest request, HttpServletResponse response)
				throws ServletException, IOException {
			String keyword = request.getParameter("keyword");//フォームから取得
			MemberDAO dao = new MemberDAO();
			List<Member>memberList = dao.findListByKeyword(keyword);//取得したキーワードで検索
			
			request.setAttribute("memberList", memberList);
			request.getRequestDispatcher("edit.jsp").forward(request, response);
			
		}
	//更新
	private void handleUpdate(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		int id = Integer.parseInt(request.getParameter("id"));
		String name = request.getParameter("name");
		String department = request.getParameter("department");
		String address = request.getParameter("address");

		MemberDAO dao = new MemberDAO();
		dao.updateMember(id, name, department, address);
		
		Member updatedMember = dao.findById(id); // 更新後の情報を再取得
	    request.setAttribute("member", updatedMember);
	    request.setAttribute("updateMessage", "更新が完了しました！");
	    request.getRequestDispatcher("edit.jsp").forward(request, response);
	}


	//退職処理
	private void handleRetire(HttpServletRequest request, HttpServletResponse response)
	        throws ServletException, IOException {

	    // 1. パラメータ取得
	    int id = Integer.parseInt(request.getParameter("id"));
	    String retireDateStr = request.getParameter("retire_date");

	    MemberDAO memberDao = new MemberDAO();
	    Member member = memberDao.findById(id);

	    // 2. バリデーション
	    if (retireDateStr == null || retireDateStr.isEmpty()) {
	        request.setAttribute("errorMessage", "退職日を入力してください");
	        request.setAttribute("member", member);
	        request.getRequestDispatcher("retire.jsp").forward(request, response);
	        return;
	    }

	    LocalDate retireDate = LocalDate.parse(retireDateStr);
	    LocalDate hireDate = member.getHireDate();

	    if (retireDate.isBefore(hireDate)) {
	        request.setAttribute("errorMessage", "退職日は入社日以降に設定してください");
	        request.setAttribute("member", member);
	        request.getRequestDispatcher("retire.jsp").forward(request, response);
	        return;
	    }

	    // 3. DB更新（退職日登録）
	    memberDao.retireMember(id, retireDateStr);

	    // 4. ユーザーアカウント無効化
	    UserDAO userDao = new UserDAO();
	    userDao.deactivateUserByEmployeeId(member.getEmployeeId());

	    // 5. 更新後の社員情報再取得
	    Member updatedMember = memberDao.findById(id);

	    // 6. 完了メッセージ設定
	    request.setAttribute("retireMessage", "退職日が登録されました");
	    request.setAttribute("member", updatedMember);

	    // 7. 編集画面へ戻す
	    request.getRequestDispatcher("edit.jsp").forward(request, response);
	}
	
	
	//退職 表示用
	private void handleRetireForm(HttpServletRequest request, HttpServletResponse response)
	        throws ServletException, IOException {
	    int id = Integer.parseInt(request.getParameter("selectedId"));
	    MemberDAO dao = new MemberDAO();
	    Member member = dao.findById(id);
	    request.setAttribute("member", member);
	    request.getRequestDispatcher("retire.jsp").forward(request, response);
	}

	
	// 入社社員新規登録画面へ
	private void handleNew(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		response.sendRedirect("new.jsp");
	}
}
