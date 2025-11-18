<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="java.util.List, bean.Member"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>新入社員・新規登録</title>
<style>
    table { border-collapse: collapse; width: 50%; margin-top: 20px; }
    th, td { border: 1px solid #ccc; padding: 8px; text-align: left; }
    th { background-color: #f2f2f2; }
</style>
</head>
<body>
<% if (request.getAttribute("message") != null) { %>
  <p style="color:green;"><%= request.getAttribute("message") %></p>
<% } %>
<h2><%= request.getAttribute("date") %> 以降に入社した社員一覧</h2>
<form action="${pageContext.request.contextPath}/menu.jsp" metod="post">
		<button type="submit">メニューに戻る</button>
	</form>
	<table border="1">
		<tr>
			<th>社員番号</th>
			<th>名前</th>
			<th>部署</th>
			<th>入社日</th>
		</tr>
		<%
      List<Member> list = (List<Member>) request.getAttribute("joinerList");
      if (list != null) {
        for (Member m : list) {
    %>
		<tr>
			<td><%= m.getEmployeeId() %></td>
			<td><%= m.getName() %></td>
			<td><%= m.getDepartment() %></td>
			<td><%= m.getHireDate() %></td>
		</tr>
		<%
        }
      } else {
    %>
		<tr>
			<td colspan="4">データがありません</td>
		</tr>
		<%
      }
    %>
	</table>
</body>
</html>