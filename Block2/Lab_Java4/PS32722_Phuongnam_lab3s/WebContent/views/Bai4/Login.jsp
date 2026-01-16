<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<style >
a{
text-decoration: none;
text-align: center;
}</style>
</head>
<body>
<mark>${message}</mark>
	<form action="/PS32722_Phuongnam_lab3s/bai4" method="post">
		Username: <input name="username" value="${username}"><br>
		Password: <input name="password" type="password" value="${password}"><br>
		<input name="remember" type="checkbox">Remember me?
		<hr>
		<button>Login</button>
		<a href="/PS32722_phuongnam_lab3">trang chủ</a>
	</form>

</body>
</html>