<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Cookie 사용</title>
</head>
<body>
EL에서 cookie 사용
<!-- cookie.이름.value -->
이름 : <span><c:out value="${ cookie.name.value }"/></span><br>
나이 : <span><c:out value="${ cookie.age.value }"/></span><br>
<a href="readCookie">쿠키 읽기(Controller안에서 쿠키 일기)</a>

</body>
</html>