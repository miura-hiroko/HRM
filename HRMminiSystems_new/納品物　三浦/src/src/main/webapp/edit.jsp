<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="dao.MemberDAO, bean.Member"%>
<%@ page import="java.util.List"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>変更画面：管理者</title>
</head>
<body>
	<%
	String role = (String) session.getAttribute("role");
	if (!"admin".equals(role)) {
		response.sendRedirect("menu.jsp");
		return;
	}
	%>
	<h2>社員情報の管理</h2>
	新入社員 登録
	<form action="EditServlet?action=new" method="post">
		<button>新規登録</button>
	</form>
	
	登録内容の編集・退職処理
	<form action="EditServlet?action=search" method="post">
	
		社員IDまたは名前<input type="text" name="keyword">
		<input type="submit" value="検索">
	</form>

	<%-- 検索結果がある場合 --%>
	<%
    List<Member> memberList = (List<Member>) request.getAttribute("memberList");
    if (memberList != null && !memberList.isEmpty()) {
%>
    <p>検索結果：</p>
    <form action="EditServlet" type="hidden" name="action" value="select">
        <table border="1">
            <tr>
                <th>選択</th>
                <th>ID</th>
                <th>名前</th>
                <th>部署</th>
                <th>住所</th>
            </tr>
            <% for (Member m : memberList) { %>
            //検索ラジオ
            <tr>
            
<td><input type="radio" name="selectedId" value="<%= m.getId() %>"></td>
    <td><%= m.getId() %></td>
    <td><%= m.getName() %></td>
    <td><%= m.getDepartment() %></td>
    <td><%= m.getAddress() %></td>

            </tr>
            <% } %>
        </table>
        <input type="submit" value="選択">
    </form>
<% }%>

	<%
	if (request.getAttribute("member") != null) {
		Member m = (Member) request.getAttribute("member");
	%>
	<%-- 更新処理フォーム --%>
	<form action="EditServlet?action=update" method="post">
		<input type="hidden" name="id" value="<%=m.getId()%>"> 名前：<input
			type="text" name="name" value="<%=m.getName()%>"><br>
		部署：<input type="text" name="department" value="<%=m.getDepartment()%>"><br>
		住所：<input type="text" name="address" value="<%=m.getAddress()%>"><br>
		<input type="submit" value="更新">
	</form>
	<%--退職処理フォーム--%>
	<form action="EditServlet?action=retire" method="post">
		<input type="hidden" name="id" value="<%=m.getId()%>">
		退職日：<input type="date" name="retire_date"><br>
		<input type="submit" value="退社処理">
	<%
	if (request.getAttribute("retireMessage") != null) {
	%>
	<p style="color: green;"><%=request.getAttribute("retireMessage")%></p>
	</form>
	<%}%>
	<%}%>
	<form action="${pageContext.request.contextPath}/LogoutServlet" method="get">
		<input type="hidden" name="message" value="ログアウト成功">
		<button>ログアウト</button>
	</form>
</body>
</html>