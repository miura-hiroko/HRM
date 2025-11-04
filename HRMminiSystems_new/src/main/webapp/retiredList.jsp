<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>退職者一覧</title>

</head>
<body>
<h2>退社者一覧</h2>

<table border="1">
  <tr>
    <th>ID</th>
    <th>社員番号</th>
    <th>名前</th>
    <th>部署</th>
    <th>入社日</th>
    <th>退社日</th>
  </tr>

<%
  List<Member> list = (List<Member>) request.getAttribute("retiredList");
  if (list != null) {
    for (Member m : list) {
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

</body>
</html>