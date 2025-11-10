<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>ログイン画面</title>
</head>
<body>

<% String error = (String) request.getAttribute("error");
   if (error != null) { %>
   <p style="color:red;"><%= error %></p>
<% } %>

<form action="${pageContext.request.contextPath}/LoginServlet" method="post">
  ユーザー名：<input type="text" name="username"><br>
  パスワード：<input type="password" name="password"><br>
  <input type="submit" value="ログイン">
</body>
</html>