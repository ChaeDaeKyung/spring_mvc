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
이름 : <span><c:out value="${ sessionScope.name }"/></span><br>
주소 : <span><c:out value="${ sessionScope.addr }"/></span><br>
<a href="useSessionValue">이동</a>
</body>
</html>