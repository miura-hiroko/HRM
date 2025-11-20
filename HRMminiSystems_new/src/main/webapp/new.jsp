<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="java.util.List"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>新規登録画面</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
<style>
    table { border-collapse: collapse; width: 50%; margin-top: 20px; }
    th, td { border: 1px solid #ccc; padding: 8px; text-align: left; }
    th { background-color: #f2f2f2; }
</style>
</head>
<body>

	<h2>社員情報の新規登録</h2>
	<form action="${pageContext.request.contextPath}/NewConfirmServlet" method="post">

		社員番号：<input type="text" name="employee_id" minlength="6" required><br>
		名前：<input type="text" name="name"><br> 
		部署：<select
			name="department" required>
			<option value="">選択してください</option>
			<option value="人事">人事</option>
			<option value="営業">営業</option>
			<option value="総務">総務</option>
		</select><br> 
		入社日：<input type="date" name="hire_date"><br>
		住所：<input type="text" name="address"><br> 
		メール：<input type="email" name="email" pattern="^[a-zA-Z0-9-_\.]+@[a-zA-Z0-9-_\.]+$" title="メールアドレスを入力してください" required><br> 
		携帯電話番号：<input type="text" name="phone" pattern="^0\d{2,3}-\d{1,4}-\d{4}$"title="ハイフンあり、で半角入力してください" required><br> 
		<input type="submit" value="登録">
	</form>

	<%
	if (request.getAttribute("error") != null) {
	%>
	<p style="color: red;"><%=request.getAttribute("error")%></p>
	<%
	}
	%>

	<form action="${pageContext.request.contextPath}/menu.jsp" method="get">
		<input type=submit value=メニューに戻る>
	</form>
</body>
</html>