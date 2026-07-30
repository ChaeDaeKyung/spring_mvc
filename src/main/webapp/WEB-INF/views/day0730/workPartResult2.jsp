<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>HttpSession</title>
</head>
<body>
sessionScope 이름 : <span><c:out value="${ sessionScope.name }"/></span><br>
requestScope 이름 : <span><c:out value="${ requestScope.name }"/></span><br>
sessionScope 나이 : <span><c:out value="${ sessionScope.age }"/></span><br>
requestScope 나이 : <span><c:out value="${ requestScope.age }"/></span><br>
<a href="workResult">다음 단계</a>
</body>
</html>