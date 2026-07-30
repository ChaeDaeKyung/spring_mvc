<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>ㅇㅇ</title>
</head>
<body>
가장 마지막 작업 페이지
sessionScope 이름 : <span><c:out value="${ sessionScope.name }"/></span><br>
sessionScope 나이 : <span><c:out value="${ sessionScope.age }"/></span><br>
<a href="workResult">저장하기</a>
<a href="getSessionAttribute">다른 Controller에서 값을 사용하기</a>
<a href="removeData">SessionAttributes의 값을 삭제</a>
<a href="removeData2">HttpSession으로 값을 삭제</a>
</body>
</html>