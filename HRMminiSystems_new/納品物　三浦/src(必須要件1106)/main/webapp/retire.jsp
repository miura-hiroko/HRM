<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>退職処理画面</title>
</head>
<body>
  <h2>退職処理</h2>

  <% Member m = (Member) request.getAttribute("member"); %>

  <p>退職対象社員：</p>
  <ul>
    <li>ID：<%= m.getId() %></li>
    <li>名前：<%= m.getName() %></li>
    <li>部署：<%= m.getDepartment() %></li>
    <li>住所：<%= m.getAddress() %></li>
  </ul>

  <form action="EditServlet?action=retire" method="post">
    <input type="hidden" name="id" value="<%= m.getId() %>">
    退職日：<input type="date" name="retire_date"><br>
    <input type="submit" value="退職処理を実行">
  </form>

  <% if (request.getAttribute("retireMessage") != null) { %>
    <p style="color: green;"><%= request.getAttribute("retireMessage") %></p>
  <% } %>

  <form action="edit.jsp" method="post">
    <input type="submit" value="編集画面に戻る">
  </form>

</body>
</html>