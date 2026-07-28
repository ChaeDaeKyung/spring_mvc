<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<h2>입력값을 처리한 결과 페이지</h2>
<img src="/common/images/daum.png"/>
<span>${ requestScope.processMethod }</span>에서 요청을 처리한 결과 페이지 입니다.

<a href="/index.html">메인페이지</a>

</body>
</html>