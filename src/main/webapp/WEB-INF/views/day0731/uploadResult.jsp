<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>업로드된 파일</title>
</head>
<body>
	업로더명 : <c:out value="${ uploadData.uploader }"/><br>
	나이 : <c:out value="${ uploadData.age }"/><br>
	파일명 : <c:out value="${ uploadData.upFileName }"/><br>
	파일 종류 : <c:out value="${ uploadData.contentType }"/><br>
	파일 사이즈 : <c:out value="${ uploadData.fileSize }"/><br>
	<a href="fileView?img=${ uploadData.upFileName }">이미지 보기</a>
</body>
</html>