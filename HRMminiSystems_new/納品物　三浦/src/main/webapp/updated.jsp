<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="bean.Member" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>更新完了画面</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

<h2><%= request.getAttribute("updateMessage") %></h2>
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


<div class="nav-buttons">
    <!-- メニューに戻る -->
    <form action="menu.jsp" method="post">
        <input type="submit" value="メニューに戻る">
    </form>

    <!-- 社員検索に戻る -->
    <form action="EditServlet?action=search" method="post">
        <input type="hidden" name="keyword" value="">
        <input type="submit" value="社員検索に戻る">
    </form>
    
	<!-- 社員一覧に戻る -->
	<form action ="${pageContext.request.contextPath}/ListServlet" method ="get">
	<input type="submit" value="社員一覧を見る">
	</form>	
    
    <!-- ログアウト -->
    <form action="LogoutServlet" method="post">
        <input type="submit" value="ログアウト">
    </form>
</div>
</body>
</html>