<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<script src="https://ajax.googleapis.com/ajax/libs/jquery/3.7.1/jquery.min.js"></script>
<script type="text/javascript">

</script>
</head>
<body>
<h2>입력폼</h2>
<img src="/common/images/daum.png"/>
<form id="frm" method="post">
<label>이름</label><input type="text" name="name"/><br>
<label>나이</label><input type="text" name="age"/><br>
<label>취미</label>
<input type="checkbox" name="hobby" value="등산"/>등산
<input type="checkbox" name="hobby" value="독서"/>독서
<input type="checkbox" name="hobby" value="음악감상"/>음악감상
<input type="checkbox" name="hobby" value="영화감상"/>영화감상
<br>
<label>요청 Mapping</label>
<input type="radio" name="selAction" class="selAction" value="paramTest">HttpServletRequest처리 요청
<input type="radio" name="selAction" class="selAction" value="paramTest2">Primitive Type 처리 요청
<input type="radio" name="selAction" class="selAction" value="paramTest3">DTO 처리 요청
<br><input type="button" value="값 전송" class="btn btn-primary btn-sm"/>

</form>

</body>
</html>