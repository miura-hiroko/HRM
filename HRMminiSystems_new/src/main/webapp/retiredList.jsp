<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="java.util.List" %>
<%@ page import="bean.Member" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>退職者一覧</title>
<style>
    table { border-collapse: collapse; width: 100%; }
    th, td { border: 1px solid #ccc; padding: 8px; text-align: left; }
    th { background-color: #f2f2f2; }
  </style>
</head>
<body>
<% if (request.getAttribute("message") != null) { %>
  <p style="color:green;"><%= request.getAttribute("message") %></p>
<% } %>
<h2>退社者一覧</h2>

<table>
  <tr>
    <th>ID</th>
    <th>社員番号</th>
    <th>名前</th>
    <th>部署</th>
    <th>入社日</th>
    <th>退社日</th>
  </tr>
  
<%
  List<Member>list = (List<Member>) request.getAttribute("retiredList");
  if (list != null) {
    for(Member m : list) {
%>
  <tr>
    <td><%= m.getId() %></td>
    <td><%= m.getEmployeeId() %></td>
    <td><%= m.getName() %></td>
    <td><%= m.getDepartment() %></td>
    <td><%= m.getHireDate() %></td>
    <td><%= m.getRetireDate() %></td>
  </tr>
<%
    }
  } else {
%>
  <tr><td colspan="6">退社者データがありません</td></tr>
<%
  }
%>
</table>
<form action="${pageContext.request.contextPath}/menu.jsp" method="post">
<input type=submit value=メニューに戻る></form>
</body>
</html>