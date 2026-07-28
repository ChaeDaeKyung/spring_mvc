<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<h2>입력 폼</h2>
	<img alt="" src="/common/images/daum.png"/><br>
	<form action="paramTest" method="post">
		<label>이름</label><input type="text" name="name"/><br>
		<label>나이</label><input type="text" name="age"/><br>
		<label>취미</label><br>
		<input type="checkbox" name="hobby" value="등산"/>등산<br>
		<input type="checkbox" name="hobby" value="독서"/>독서<br>
		<input type="checkbox" name="hobby" value="음악감상"/>음악감상<br>
		<input type="checkbox" name="hobby" value="영화감상"/>영화감상<br>
		<input type="submit" value="값 전송" class="btn btn-primary btn-sm"/>
	</form>
</body>
</html>