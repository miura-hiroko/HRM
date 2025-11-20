<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="bean.Member" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>退職処理確認画面</title>
<style>
    table { border-collapse: collapse; width: 50%; margin-top: 20px; }
    th, td { border: 1px solid #ccc; padding: 8px; text-align: left; }
    th { background-color: #f2f2f2; }
</style>
</head>
<body>
<h2>退職処理確認</h2>

<%
    Member m = (Member) request.getAttribute("member");
    String retireDate = (String) request.getAttribute("retireDate");
%>

<p>以下の社員を退職処理します：</p>

<table>
    <tr><th>ID</th><td><%=m.getId()%></td></tr>
    <tr><th>名前</th><td><%=m.getName()%></td></tr>
    <tr><th>部署</th><td><%=m.getDepartment()%></td></tr>
    <tr><th>住所</th><td><%=m.getAddress()%></td></tr>
    <tr><th>メール</th><td><%=m.getEmail()%></td></tr>
    <tr><th>電話</th><td><%=m.getPhone()%></td></tr>
    <tr><th>退職日</th><td><%=retireDate%></td></tr>
</table>

<!-- 確定ボタン -->
<form action="EditServlet?action=retireCommit" method="post">
	<input type="hidden" name="id" value="<%=m.getId()%>">
	<input type="hidden" name="name" value="<%=m.getName()%>">
 	<input type="hidden" name="department" value="<%=m.getDepartment()%>">
    <input type="hidden" name="address" value="<%=m.getAddress()%>">
    <input type="hidden" name="email" value="<%=m.getEmail()%>">
    <input type="hidden" name="phone" value="<%=m.getPhone()%>">
  	<input type="hidden" name="retire_date" value="<%=retireDate%>">
  	<input type="submit" value="確定">
</form>

<!-- 戻るボタン -->

<form action="EditServlet?action=select" method="post">
    <input type="hidden" name="selectedId" value="<%=m.getId()%>">
    <input type="hidden" name="name" value="<%=m.getName()%>">
    <input type="hidden" name="department" value="<%=m.getDepartment()%>">
    <input type="hidden" name="address" value="<%=m.getAddress()%>">
    <input type="hidden" name="email" value="<%=m.getEmail()%>">
    <input type="hidden" name="phone" value="<%=m.getPhone()%>">
    <input type="hidden" name="retire_date" value="<%=retireDate%>">
    <input type="submit" value="戻る">
</form>

</body>
</html>