<%@ page contentType="text/html; charset=UTF-8" %>
<%@ page import="bean.Member" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>退職処理画面</title>
<style>
    table { border-collapse: collapse; width: 50%; margin-top: 20px; }
    th, td { border: 1px solid #ccc; padding: 8px; text-align: left; }
    th { background-color: #f2f2f2; }
</style>
</head>
<body>
  
<%
    Member m = (Member) request.getAttribute("member");
%>

<section>
    <h3>退職処理</h3>
    <p>社員番号: <%= m.getEmployeeId() %></p>
    <p>氏名: <%= m.getName() %></p>
    <p>部署: <%= m.getDepartment() %></p>
    <p>入社日: <%= m.getHireDate() %></p>

    <% if (request.getAttribute("errorMessage") != null) { %>
        <p style="color:red;"><%= request.getAttribute("errorMessage") %></p>
    <% } %>

    <form action="EditServlet?action=retire" method="post">
        <input type="hidden" name="id" value="<%= m.getId() %>">
        退職日：<input type="date" name="retire_date"><br>
        <input type="submit" value="退職処理">
    </form>
</section>
</body>
</html>