<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="bean.User" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>メニュー画面</title>
</head>
<body>
<% 
User user = (User) session.getAttribute("user"); 
%>

<h2>ようこそ、<%= user.getUsername() %> さん！</h2>
<%
String role = (String) session.getAttribute("role");
  if (role != null) {
%>
  <form action="ListServlet" method="get"><button>一覧表示</button></form>
  <form action="RetiredListServlet" method="get"><button>退職者一覧</button></form>
  <form action="ActiveListServlet" method="get"><button>入社者一覧</button></form> 
<%
 if ("admin".equals(role)) {
%>
<h3>管理者権限</h3>
  <form action="edit.jsp"><button>変更</button>（新規・編集・退職）</form>
  
  <% 
    }
  }
  %> 

</body>
</html>