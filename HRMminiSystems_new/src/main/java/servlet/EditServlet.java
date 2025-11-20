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
		case "retireConfirm":
			handleRetireConfirm(request, response);
			break;
		case "retireCommit":
			handleRetireCommit(request, response);
			break;
		case "updateConfirm":
			handleUpdateConfirm(request, response);
			break;
		case "updateCommit":
			handleUpdateCommit(request, response);
			break;
		case "new": //新規登録フォームへ遷移
			handleNew(request, response);
			break;
		default:
			response.sendRedirect("menu.jsp");
		}
	}

	// 検索結果選択 or 戻る対応
		private void handleSelect(HttpServletRequest request, HttpServletResponse response)
				throws ServletException, IOException {
			String selectedId= request.getParameter("selectedId");
			int id = Integer.parseInt(selectedId);
			MemberDAO dao = new MemberDAO();
			Member member = dao.findById(id);
			
			//hiddenで渡された値があれば上書き（確認画面から戻る場合）

			String name = request.getParameter("name");
			String department = request.getParameter("department");
			String address = request.getParameter("address");
			String email = request.getParameter("email");
			String phone = request.getParameter("phone");
			String retireDate = request.getParameter("retire_date");


			if (name != null && !name.isEmpty()) member.setName(name);
			if (department != null && !department.isEmpty()) member.setDepartment(department);
			if (address != null && !address.isEmpty()) member.setAddress(address);
			if (email != null && !email.isEmpty()) member.setEmail(email);
			if (phone != null && !phone.isEmpty()) member.setPhone(phone);
			
			request.setAttribute("member", member);
			request.setAttribute("retireDate", retireDate); // edit.jspで退職日を再表示
			
			request.getRequestDispatcher("edit.jsp").forward(request, response);
		}
		
	//検索処理
		private void handleSearch(HttpServletRequest request, HttpServletResponse response)
				throws ServletException, IOException {
			String keyword = request.getParameter("keyword");//フォームから取得
			MemberDAO dao = new MemberDAO();
			List<Member>memberList = dao.findListByKeyword(keyword);//取得したキーワードで検索
			
			request.setAttribute("memberList", memberList);
			request.getRequestDispatcher("edit.jsp").forward(request, response);
			
		}
		
	//更新処理
	private void handleUpdate(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		
		int id = Integer.parseInt(request.getParameter("id"));
		String name = request.getParameter("name");
		String department = request.getParameter("department");
		String address = request.getParameter("address");
		String email= request.getParameter("email");
		String phone= request.getParameter("phone");
	
		MemberDAO dao = new MemberDAO();
		dao.updateMember(id, name, department, address,email,phone);
		
		Member updatedMember = dao.findById(id); // 更新後の情報を再取得
	    request.setAttribute("member", updatedMember);
	    request.setAttribute("updateMessage", "更新が完了しました！");
	    //request.setAttribute("actionType", "update");
	    request.getRequestDispatcher("edit.jsp").forward(request, response);
	    //request.getRequestDispatcher("confirm.jsp").forward(request, response);
	}
	
	//退職処理
	/*private void handleRetire(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		int id = Integer.parseInt(request.getParameter("id"));
		String retireDate = request.getParameter("retire_date");

		MemberDAO dao = new MemberDAO();
		dao.retireMember(id, retireDate);
		
		request.setAttribute("retireMessage", "退職日が登録されました");
		Member updatedMember = dao.findById(id);
		request.setAttribute("member",updatedMember); // 退職後の状態を再取得して表示
		//request.setAttribute("actionType", "retire");
		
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
	}*/


	// 退職処理確認画面表示
	private void handleRetireConfirm(HttpServletRequest request, HttpServletResponse response)
	        throws ServletException, IOException {
	    int id = Integer.parseInt(request.getParameter("id"));
	    String name = request.getParameter("name");
	    String department = request.getParameter("department");
	    String address = request.getParameter("address");
	    String email = request.getParameter("email");
	    String phone = request.getParameter("phone");
	    String retireDate = request.getParameter("retire_date");
	    // Memberオブジェクトを作成して確認画面に渡す
	    Member member = new Member();
	    member.setId(id);
	    member.setName(name);
	    member.setDepartment(department);
	    member.setAddress(address);
	    member.setEmail(email);
	    member.setPhone(phone);

	    //MemberDAO dao = new MemberDAO();
	    //Member member = dao.findById(id);

	    request.setAttribute("member", member);
	    request.setAttribute("retireDate", retireDate);
	    request.getRequestDispatcher("retireConfirm.jsp").forward(request, response);
	}

	// DB登録＆完了画面
	private void handleRetireCommit(HttpServletRequest request, HttpServletResponse response)
	        throws ServletException, IOException {
	    int id = Integer.parseInt(request.getParameter("id"));
	    String name = request.getParameter("name");
	    String department = request.getParameter("department");
	    String address = request.getParameter("address");
	    String email = request.getParameter("email");
	    String phone = request.getParameter("phone");
	    String retireDate = request.getParameter("retire_date");
	    
	    //退職日チェック
	    if (retireDate == null || retireDate.isEmpty()) {
	    	request.setAttribute("errorMessage", "退職日が入力されていません");
	    //入力内容を保持 edit.jspにもどす

	    Member member = new Member();
	    member.setId(id);
	    member.setName(name);
	    member.setDepartment(department);
	    member.setAddress(address);
	    member.setEmail(email);
	    member.setPhone(phone);
	    request.setAttribute("member", member);
	    request.setAttribute("retireDate", retireDate);

        request.getRequestDispatcher("edit.jsp").forward(request, response);
	    return;
	    }
	    
	    //DB更新処理
	    MemberDAO dao = new MemberDAO();
	    dao.updateMember(id, name, department, address, email, phone);
	    dao.retireMember(id, retireDate);

	    //最新情報を取得
	    Member member = dao.findById(id);
	    
	    //JSPに渡す　完了画面へ
	    request.setAttribute("member", member);
	    request.setAttribute("retireMessage", "退職処理が完了しました");

	    request.getRequestDispatcher("retired.jsp").forward(request, response);
	}

		// 編集処理 確認画面表示
		private void handleUpdateConfirm(HttpServletRequest request, HttpServletResponse response)
		        throws ServletException, IOException {
		    int id = Integer.parseInt(request.getParameter("id"));
		    String name = request.getParameter("name");
		    String department = request.getParameter("department");
		    String address = request.getParameter("address");
		    String email = request.getParameter("email");
		    String phone = request.getParameter("phone");
		    //String retireDate = request.getParameter("retire_date");
		    // Memberオブジェクトを作成して確認画面に渡す
		    Member member = new Member();
		    member.setId(id);
		    member.setName(name);
		    member.setDepartment(department);
		    member.setAddress(address);
		    member.setEmail(email);
		    member.setPhone(phone);

		    //MemberDAO dao = new MemberDAO();
		    //Member member = dao.findById(id);

		    request.setAttribute("member", member);
		    request.getRequestDispatcher("updateConfirm.jsp").forward(request, response);
		}
		// 編集　DB登録＆完了画面
		private void handleUpdateCommit(HttpServletRequest request, HttpServletResponse response)
		        throws ServletException, IOException {
		    int id = Integer.parseInt(request.getParameter("id"));
		    String name = request.getParameter("name");
		    String department = request.getParameter("department");
		    String address = request.getParameter("address");
		    String email = request.getParameter("email");
		    String phone = request.getParameter("phone");
		    //String retireDate = request.getParameter("retire_date");
		    
		    //DB更新処理
		    MemberDAO dao = new MemberDAO();
		    dao.updateMember(id, name, department, address, email, phone);
		   
		    //最新情報を取得
		    Member member = dao.findById(id);
		    
		    //JSPに渡す　完了画面へ
		    request.setAttribute("member", member);
		    request.setAttribute("updateMessage", "更新処理が完了しました");

		    request.getRequestDispatcher("updated.jsp").forward(request, response);
		}

	// 新規登録画面へ
	private void handleNew(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		response.sendRedirect("new.jsp");
	}
}
