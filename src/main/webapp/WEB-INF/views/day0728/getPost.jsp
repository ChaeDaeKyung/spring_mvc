<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<h2>GET방식이나 POST방식의 요청되더라도 응답이 되어야하는 페이지</h2>
	<%= request.getMethod() %> <br>
	<a href="/index.html">메인페이지</a>
</body>
</html>