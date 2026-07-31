<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>업로드된 이미지 보기</title>
</head>
<body>
	<h2>업로드된 이미지</h2>
	<img src="/upload/${ param.img }"/>
	<img src="/upload/${ requestScope.imgURL }"/>
</body>
</html>