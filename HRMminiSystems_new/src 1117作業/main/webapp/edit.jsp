<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="dao.MemberDAO, bean.Member"%>
<%@ page import="java.util.List"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>変更画面：管理者</title>
<style>
table {
	border-collapse: collapse;
	width: 80%;
	margin-top: 20px;
}

th, td {
	border: 1px solid #ccc;
	padding: 8px;
	text-align: left;
}

th {
	background-color: #f2f2f2;
}
</style>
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

	<h3>新入社員 登録</h3>
	<form action="EditServlet?action=new" method="post">
		<button>新規登録</button>
	</form>


	<h3>登録内容の編集</h3>
	<%
	Member member = (Member) request.getAttribute("member");
	List<Member> memberList = (List<Member>) request.getAttribute("memberList");
	%>

	<!-- 検索フォーム -->
	<form action="EditServlet?action=search" method="post">
		社員IDまたは名前<input type="text" name="keyword"> <input
			type="submit" value="検索">
	</form>

	<!-- 検索結果表示 -->
	<%
	if (memberList != null && memberList.isEmpty()) {
	%>
	<p style="color: red;">該当する社員が見つかりませんでした。</p>
	<%
	} else if (memberList != null) {
	%>

	<h3>検索結果：</h3>
	<form action="EditServlet?action=select" method="post">
		<table>
			<tr>
				<th>選択</th>
				<th>ID</th>
				<th>名前</th>
				<th>部署</th>
				<th>住所</th>
				<th>メール</th>
				<th>電話</th>
			</tr>

			<%
			for (Member m : memberList) {
			%>
			<tr>
				<td><input type="radio" name="selectedId"
					value="<%=m.getId()%>" required></td>
				<td><%=m.getId()%></td>
				<td><%=m.getName()%></td>
				<td><%=m.getDepartment()%></td>
				<td><%=m.getAddress()%></td>
				<td><%=m.getEmail()%></td>
				<td><%=m.getPhone()%></td>
			</tr>
			<%
			}
			%>
		</table>
		<input type="submit" value="選択して編集">
	</form>
	<%
	}
	%>
	<%
	if (request.getAttribute("member") != null) {
		Member m = (Member) request.getAttribute("member");
	%>
	<!-- 編集フォーム -->

	<h3>編集</h3>
	<form action="EditServlet?action=update" method="post">
		<input type="hidden" name="id" value="<%=m.getId()%>"> 名前：<input
			type="text" name="name"
			value="<%=m.getName() != null ? m.getName() : ""%>"><br>
		部署：<input type="text" name="department"
			value="<%=m.getDepartment() != null ? m.getDepartment() : ""%>"><br>
		住所：<input type="text" name="address"
			value="<%=m.getAddress() != null ? m.getAddress() : ""%>"><br>
		メール：<input type="text" name="email"
			value="<%=m.getEmail() != null ? m.getEmail() : ""%>"><br>
		電話：<input type="text" name="phone"
			value="<%=m.getPhone() != null ? m.getPhone() : ""%>"><br>
		<input type="submit" value="更新">
	</form>

	<%
	if (request.getAttribute("updateMessage") != null) {
	%>
	<p style="color: green;"><%=request.getAttribute("updateMessage")%></p>
	<%
	}
	%>
	<%--退職フォーム--%>
	<h3>退職処理</h3>
	<!-- エラーメッセージ表示 -->
	<%
	if (request.getAttribute("errorMessage") != null) {
	%>
	<p style="color: red;"><%=request.getAttribute("errorMessage")%></p>
	<%
	}
	%>

	<form action="EditServlet?action=retire" method="post">
		<input type="hidden" name="id" value="<%=m.getId()%>"> 退職日：<input
			type="date" name="retire_date"><br> <input type="submit"
			value="退職処理">
	</form>
	<%--退職メッセージ表示--%>
	<%
	if (request.getAttribute("retireMessage") != null) {
	%>
	<p style="color: green;"><%=request.getAttribute("retireMessage")%></p>
	<%
	}
	%>
	<%
	}
	%>

	<%-- メニューに戻る --%>
	<form action="${pageContext.request.contextPath}/menu.jsp"
		method="post">
		<input type=submit value=メニューに戻る>
	</form>
</body>
</html>