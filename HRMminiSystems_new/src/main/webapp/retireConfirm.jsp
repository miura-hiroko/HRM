<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>退職処理確認画面</title>
<style>
    table { border-collapse: collapse; width: 50%; margin-top: 20px; }
    th, td { border: 1px solid #ccc; padding: 8px; text-align: left; }
    th { background-color: #f2f2f2; }
</style>
</head>
<body>
<h2>退職処理の確認</h2>
<p>以下の社員を退職処理します：</p>
<ul>
  <li>ID：${member.id}</li>
  <li>氏名：${member.name}</li>
  <li>部署：${member.department}</li>
</ul>

<form action="RetireServlet" method="post">
  <input type="hidden" name="id" value="${member.id}">
  退職日：<input type="date" name="retirementDate" required>
  <input type="submit" value="退職処理を実行">
</form>

</body>
</html>