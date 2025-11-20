<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ page import="bean.Member" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>登録完了画面</title>
<style>
    body { font-family: Arial, sans-serif; margin: 20px; }
    .success { color: green; font-weight: bold; font-size: 18px; }
    .nav-buttons { margin-top: 20px; }
    .nav-buttons form { display: inline-block; margin-right: 10px; }
    table { border-collapse: collapse; width: 50%; margin-top: 20px; }
    th, td { border: 1px solid #ccc; padding: 8px; text-align: left; }
    th { background-color: #f2f2f2; }
</style>
</head>
<body>
 <h2 class="success">登録が完了しました</h2>
<%
    Member member = (Member) request.getAttribute("member");
%>
<table>
    <tr><th>社員番号</th><td><%= member.getEmployeeId() %></td></tr>
    <tr><th>名前</th><td><%= member.getName() %></td></tr>
    <tr><th>部署</th><td><%= member.getDepartment() %></td></tr>
    <tr><th>入社日</th><td><%= member.getHireDate() !=null ? member.getHireDate(): "ー" %></td></tr>
    <tr><th>退職日</th><td><%= member.getRetireDate() != null ? member.getRetireDate() : "ー" %></td></tr>
    <tr><th>住所</th><td><%= member.getAddress() %></td></tr>
    <tr><th>メール</th><td><%= member.getEmail() %></td></tr>
    <tr><th>電話番号</th><td><%= member.getPhone() %></td></tr>
</table>

<div class="nav-buttons">
<!-- メニューに戻る -->
<form action="${pageContext.request.contextPath}/menu.jsp" method="get">
<input type=submit value=メニューに戻る></form>

<!-- 一覧表示へ -->
<form action ="${pageContext.request.contextPath}/ListServlet" method ="get">
<input type=submit value=社員一覧を見る></form>

<!-- ログアウト -->
<form action="LogoutServlet" method="post">
<input type="submit" value="ログアウト"></form>
</div>
</body>
</html>