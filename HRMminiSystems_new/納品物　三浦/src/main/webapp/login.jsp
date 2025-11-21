<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>ログイン画面</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

<% String error = (String) request.getAttribute("error");
   if (error != null) { %>
   <p style="color:red;"><%= error %></p>
<% } %>

<form action="${pageContext.request.contextPath}/LoginServlet" method="post">
<label for = username>ユーザー名</label>
<input type="text" name="username"><br>
<label for = password>パスワード</label>
<input type="password" name="password"><br>
 <input type="submit" value="ログイン">
</body>
</html>