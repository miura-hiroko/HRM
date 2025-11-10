package servlet;

import java.io.IOException;
import java.lang.reflect.Member;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.MemberDAO;


@WebServlet("/RetireServlet")
public class RetireServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
//確認画面表示
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String idParam = request.getParameter("id");// 送られた社員ID
		String dateParam = request.getParameter("retirementDate"); // ← 入力された退職日

        if (idParam == null || idParam.isEmpty()) {
            response.sendRedirect("edit.jsp");
            return;
        }

        int id = Integer.parseInt(idParam);
        MemberDAO dao = new MemberDAO();
        Member member = (Member) dao.findById(id);

        request.setAttribute("member", member);
        request.getRequestDispatcher("confirmRetire.jsp").forward(request, response);
    }

    // 退職処理実行（POST）
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String idParam = request.getParameter("id");
        String dateParam = request.getParameter("retireDate");

        if (idParam == null || dateParam == null || idParam.isEmpty() || dateParam.isEmpty()) {
            request.setAttribute("error", "退職日またはIDが未入力です。");
            request.getRequestDispatcher("retireConfirm.jsp").forward(request, response);
            return;
        }

        int id = Integer.parseInt(idParam);
        String retireDate = dateParam; // StringのままDAOにわたす

        MemberDAO dao = new MemberDAO();
        dao.retireMember(id, retireDate);

        response.sendRedirect("RetiredListServlet?date=" + retireDate);
    }

	}

