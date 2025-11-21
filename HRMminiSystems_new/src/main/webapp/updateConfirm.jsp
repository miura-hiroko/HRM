<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="bean.Member" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>編集内容確認</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

<h2>編集内容の確認</h2>
<%
    Member member = (Member) request.getAttribute("member");
%>
<table>
 <tr><th>ID</th><td><%= member.getId() %></td></tr>
    <tr><th>名前</th><td><%= member.getName() %></td></tr>
    <tr><th>部署</th><td><%= member.getDepartment() %></td></tr>
    <tr><th>住所</th><td><%= member.getAddress() %></td></tr>
    <tr><th>メール</th><td><%= member.getEmail() %></td></tr>
    <tr><th>電話</th><td><%= member.getPhone() %></td></tr>
</table>

<form action="EditServlet?action=updateCommit" method="post">
    <input type="hidden" name="id" value="<%= member.getId() %>">
    <input type="hidden" name="name" value="<%= member.getName() %>">
    <input type="hidden" name="department" value="<%= member.getDepartment() %>">
    <input type="hidden" name="address" value="<%= member.getAddress() %>">
    <input type="hidden" name="email" value="<%= member.getEmail() %>">
    <input type="hidden" name="phone" value="<%= member.getPhone() %>">
    <input type="submit" value="この内容で更新">
</form>

<form action="EditServlet?action=select" method="post">
    <input type="hidden" name="selectedId" value="<%= member.getId() %>">
    <input type="hidden" name="name" value="<%= member.getName() %>">
    <input type="hidden" name="department" value="<%= member.getDepartment() %>">
    <input type="hidden" name="address" value="<%= member.getAddress() %>">
    <input type="hidden" name="email" value="<%= member.getEmail() %>">
    <input type="hidden" name="phone" value="<%= member.getPhone() %>">
    <input type="submit" value="戻って修正">
</form>

</body>
</html>