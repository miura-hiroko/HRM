<%@ page contentType="text/html; charset=UTF-8" %>
<%@ page import="bean.Member" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>退職処理完了画面</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
  <!-- メッセージ-->
  <h2>退職処理が完了しました</h2>
<%
    Member m = (Member) request.getAttribute("member");
%>

<table>
    <tr><th>ID</th><td><%=m.getId()%></td></tr>
    <tr><th>名前</th><td><%=m.getName()%></td></tr>
    <tr><th>部署</th><td><%=m.getDepartment()%></td></tr>
    <tr><th>退職日</th><td><%=m.getRetireDate()%></td></tr>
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
    
	<!-- 退職者一覧に戻る -->
<form action ="${pageContext.request.contextPath}/RetiredListServlet" method ="get">
<input type=submit value=退職者一覧を見る></form>
	
    
    <!-- ログアウト -->
    <form action="LogoutServlet" method="post">
        <input type="submit" value="ログアウト">
    </form>
</div>
</body>
</html>