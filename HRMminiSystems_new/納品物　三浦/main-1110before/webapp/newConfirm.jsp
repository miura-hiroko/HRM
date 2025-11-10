<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>新規登録確認画面</title>
</head>
<body>
<% String message = (String) request.getAttribute("message"); %>
<% if (message != null) { %>
    <p style="color: green;"><%= message %></p>
<% } %>
 <h2>登録内容の確認</h2>
    <p>社員番号：<%= request.getAttribute("employeeId") %></p>
    <p>名前：<%= request.getAttribute("name") %></p>
    <p>部署：<%= request.getAttribute("department") %></p>
    <p>入社日：<%= request.getAttribute("hireDate") %></p>
    <p>住所：<%= request.getAttribute("address") %></p>
    <p>メール：<%= request.getAttribute("email") %></p>
    <p>電話番号：<%= request.getAttribute("phone") %></p>

    <form action="${pageContext.request.contextPath}/menu.jsp" method="get">
        <input type="submit" value="メニューに戻る">
    </form>

</body>
</html>