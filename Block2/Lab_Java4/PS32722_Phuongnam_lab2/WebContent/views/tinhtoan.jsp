<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Input tam giacs</title>
<link rel="stylesheet" href="views/stylesb2.css">
</head>
<body>
<form class="fmdesign" action="/PS32722_Phuongnam_lab2/bai1" method="post">
   <input name="a" placeholder="cạnh a?" value="${param.a}"><br>
<input name="b" placeholder="cạnh b?" value="${param.b }"><br>
<input name="c" placeholder="cạnh c?" value=" ${param.c}"><br>

    <button formaction="/PS32722_Phuongnam_lab2/chuvi">Tính chu vi</button>
    <button formaction="/PS32722_Phuongnam_lab2/dientich">Tính diện tích</button> <br>
    <a href="/PS32722_Phuongnam_lab2">Ve Trang Chu</a>
</form>

<h3>${message}</h3>
<h3>${dt}</h3>


</body>
</html>