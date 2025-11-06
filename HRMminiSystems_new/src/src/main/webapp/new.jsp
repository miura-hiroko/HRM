<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>新規登録画面</title>
</head>
<body>
<h2>社員情報の新規登録</h2>
<form action="${pageContext.request.contextPath}/NewServlet" method="post">

  社員番号：<input type="text" name="employee_id"><br>
  名前：<input type="text" name="name"><br>
  部署：<input type="text" name="department"><br>
  入社日：<input type="date" name="hire_date"><br>
  住所：<input type="text" name="address"><br>
  メール：<input type="email" name="email"><br>
  電話番号：<input type="text" name="phone"><br>
  <input type="submit" value="登録">
</form>
<form action="${pageContext.request.contextPath}/menu.jsp" method="get">
<input type=submit value=メニューに戻る></form>
</body>
</html>