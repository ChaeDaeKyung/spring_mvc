<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>File Upload</title>
</head>
<body>
	<h2>파일 업로드 폼</h2>
	<form action="fileProcess" enctype="multipart/form-data" method="post">
		업로더 : <input type="text" name="uploader"/><br>
		나이 : <input type="text" name="age"/><br>
		<input type="file" name="upFile"/><br>
		<input type="submit" value="upload"/>
	</form>
</body>
</html>