<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>BÀi 3</title>
<link rel="stylesheet" type="text/css" href="views/cssform.css">
</head>
<body>
	<form class="desfm" action="/bai3" method="post">
	Tên Đăng Nhập: <br> <input name="username"> <br/>
	Mật Khẩu: <input name="password" type="password"><br>
	Giới tính: 
	<input name="gender" type="radio" value="Nam"> Nam
	<input name="gender" type="radio" value="Nữ"> Nữ <br>
	Tình trạng hôn nhân:<br>
	
	<input name="married" id="married" value="Đã có gia đình" type="checkbox">Đã có gia đình? <br>
	Sở thích:
	<input name="hobbie" type="checkbox" value="Đọc sách">Đọc sách
	<input name="hobbie" type="checkbox" value="Du Lịch">Du lịch
	<input name="hobbie" type="checkbox" value="Âm Nhạc"> Âm nhạc
	<input name="hobbie" type="checkbox" value="Khác">Khác<br>
	Quốc tịch: <select name="country">
	<option value="VN">Việt Nam</option> <br>
	<option value="Us">United States</option><br>
	<option value="canada">Canada</option> <br>
	<option value="Korea">Korea</option><br>
	<option value="Brazil">Brazil</option> <br>
	<option value="China">China</option><br>
	</select>
	Ghi Chú: <textarea name="note" row="3" col="30"></textarea> <hr/>
	<button formaction="/PS32722_Phuongnam_lab2/bai3">Đăng Ký</button>
	<a href="/PS32722_Phuongnam_lab2">Ve trang Chu</a>
	</form>

</body>
</html>