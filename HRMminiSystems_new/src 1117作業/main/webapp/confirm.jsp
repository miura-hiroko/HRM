<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ page import="bean.Member" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>登録完了画面</title>
</head>
<body>
<style>
    table { border-collapse: collapse; width: 50%; margin-top: 20px; }
    th, td { border: 1px solid #ccc; padding: 8px; text-align: left; }
    th { background-color: #f2f2f2; }
</style>
</head>
<body>

<%
    String actionType = (String) request.getAttribute("actionType");
    Member member = (Member) request.getAttribute("member");
%>

<h2>
<%
    if ("update".equals(actionType)) {
        out.print("更新が完了しました");
    } else if ("retire".equals(actionType)) {
        out.print("退職処理が完了しました");
    } else if ("new".equals(actionType)) {
        out.print("新規登録が完了しました");
    } else {
        out.print("処理が完了しました");
    }
%>
</h2>
<p>以下の内容です：</p>
<table>
<tr><th>ID</th><td><%= member.getId() %></td></tr>
    <tr><th>社員番号</th><td><%= member.getEmployeeId() %></td></tr>
    <tr><th>名前</th><td><%= member.getName() %></td></tr>
    <tr><th>部署</th><td><%= member.getDepartment() %></td></tr>
    <tr><th>入社日</th><td><%= member.getHireDate() !=null ? member.getHireDate(): "ー" %></td></tr>
     <tr><th>退職日</th><td><%= member.getRetireDate() != null ? member.getRetireDate() : "ー" %></td></tr>
    <tr><th>住所</th><td><%= member.getAddress() %></td></tr>
    <tr><th>メール</th><td><%= member.getEmail() %></td></tr>
    <tr><th>電話番号</th><td><%= member.getPhone() %></td></tr>
</table>
<!-- メニューに戻る -->
<form action="${pageContext.request.contextPath}/menu.jsp" method="get">
<input type=submit value=メニューに戻る></form>

<!-- 一覧表示へ -->
<form action ="${pageContext.request.contextPath}/ListServlet" method ="get">
<input type=submit value=社員一覧を見る></form>
</body>
</html>