<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<style>
a{
text-decoration: none;
text-align: center;
}
</style>
<body>
	<h1>Send Email</h1>
	<mark>${message}</mark>
	<form action="/PS32722_Phuongnam_lab3s/bai5" method="post">
		Form: <input name="form" value="systemmanagementstoresport@gmail.com"><br> 
		To: <input name="to" value="namvpps32722@fpt.edu.vn"><br>
		Subject: <input name="subject"><br>
		 Body:
		<textarea name="body" rows="3" cols="30"></textarea>
		<br>
		<hr>
		<button>Send</button>
		<a href="/PS32722_phuongnam_lab3">trang chủ</a>
	</form>
</body>
</html>