<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>新規登録入力内容の確認</title>
<style>
    table { border-collapse: collapse; width: 50%; margin-top: 20px; }
    th, td { border: 1px solid #ccc; padding: 8px; text-align: left; }
    th { background-color: #f2f2f2; }
</style>
</head>
<body>

 <h2>入力内容の確認</h2>
 <p>社員番号：${employee_id}</p>
<p>名前：${name}</p>
<p>部署：${department}</p>
<p>入社日：${hire_date}</p>
<p>住所：${address}</p>
<p>メール：${email}</p>
<p>電話番号：${phone}</p>

 <!-- 登録ボタン -->
 
<form action="${pageContext.request.contextPath}/NewServlet" method="post">
  <input type="hidden" name="employee_id" value="${employee_id}">
  <input type="hidden" name="name" value="${name}">
  <input type="hidden" name="department" value="${department}">
  <input type="hidden" name="hire_date" value="${hire_date}">
  <input type="hidden" name="address" value="${address}">
  <input type="hidden" name="email" value="${email}">
  <input type="hidden" name="phone" value="${phone}">
  <input type="submit" value="登録">
</form>

<!-- 戻るボタン -->
<form action="${pageContext.request.contextPath}/new.jsp" method="get">
  <input type="submit" value="戻る">
</form>

 
<form action="${pageContext.request.contextPath}/menu.jsp" method="get">
        <input type="submit" value="メニューに戻る">
</form>

</body>
</html>