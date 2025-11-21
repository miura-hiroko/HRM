<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="bean.User"%>

<!DOCTYPE html>
<html>
<head>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
<meta charset="UTF-8">
<title>メニュー画面</title>
<style>
    body { font-family: Arial, sans-serif; margin: 20px; }
</style>
</head>
<body>
	<%
	User user = (User) session.getAttribute("user");

	if (user == null) {
		response.sendRedirect("login.jsp");
		return;
	}
	%>

	<h2>
	<%
	String name = (String) session.getAttribute("name");
	%>
		ようこそ、<%= name %>さん！
	</h2>
	<%
	String role = (String) session.getAttribute("role");
	if (role != null) {
	%>
	<form action="${pageContext.request.contextPath}/ListServlet" method="get">
		<input type="hidden" name="message" value="ログイン成功">
		<button>社員一覧</button>
		<input type="date" name="date">:指定なし：全件,  日付指定あり：在職者一覧
	</form> 
	    
	<form action="${pageContext.request.contextPath}/JoinerListServlet"
		method="get">
		<input type="hidden" name="message" value="ログイン成功">
		<button>新入社員一覧</button>
		<input type="date" name="date">：日付指定以降に入社される方の一覧
	</form>
	<form action="${pageContext.request.contextPath}/RetiredListServlet"
		method="get">
		<input type="hidden" name="message" value="ログイン成功">
		<button>退職者一覧</button>
		 <input type="date" name="date">：指定日以降に退職する方の一覧
	</form>
	
	<%
	if ("admin".equals(role)) {
	%>
	<h3>管理者権限</h3>
	<form action="edit.jsp">
		<button>変更</button>(新規・編集・退職）	
	</form>
	<%
	}
	}
	%>
	<form action="${pageContext.request.contextPath}/login.jsp" method="post">
<input type=submit value=ログインに戻る></form>
</body>
</html>