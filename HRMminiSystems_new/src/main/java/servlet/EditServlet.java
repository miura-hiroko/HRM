package servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import bean.Member;
import dao.MemberDAO;


@WebServlet("/EditServlet")
public class EditServlet extends HttpServlet {
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
	request.setCharacterEncoding("UTF-8");
    String action = request.getParameter("action");
    String role = (String) request.getSession().getAttribute("role");
    //管理者かどうか
    if (!"admin".equals(role)) {
        response.sendRedirect("menu.jsp");
        return;
      }
    
    switch (action) {
    case "search": //検索
      handleSearch(request, response);
      break;
    case "update": //更新
      handleUpdate(request, response);
      break;
    case "retire": //退職
      handleRetire(request, response);
      break;
    case "new": //入社一覧
      handleNew(request, response);
      break;
    default:
      response.sendRedirect("menu.jsp");
  }
}
	//検索
private void handleSearch(HttpServletRequest request, HttpServletResponse response)
	      throws ServletException, IOException {
	    String keyword = request.getParameter("keyword");
	    MemberDAO dao = new MemberDAO();
	    Member member = (Member) dao.findByKeyword(keyword);
	    request.setAttribute("member", member);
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
	    response.sendRedirect("edit.jsp");
	  }
	//退職
private void handleRetire(HttpServletRequest request, HttpServletResponse response)
	      throws ServletException, IOException {
	    int id = Integer.parseInt(request.getParameter("id"));
	    String retireDate = request.getParameter("retire_date");

	    MemberDAO dao = new MemberDAO();
	    dao.retireMember(id, retireDate);
	    request.setAttribute("retireMessage", "退職日が登録されました");
	    request.getRequestDispatcher("edit.jsp").forward(request, response);
	    //response.sendRedirect("edit.jsp");
	  }

// 入社社員新規登録画面へ
private void handleNew(HttpServletRequest request, HttpServletResponse response)
	      throws ServletException, IOException {
	    response.sendRedirect("new.jsp");
	  }
	}

