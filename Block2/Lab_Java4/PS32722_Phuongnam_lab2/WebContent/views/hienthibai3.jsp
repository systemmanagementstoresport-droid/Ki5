<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link rel="stylesheet" type="text/css" href="views/styleshienthib2.css">
</head>
<body>
<div class="container">
    <h2>Thông Tin Đăng ký</h2>
    <ul>
        <li><b>Tên đăng nhập:</b> ${username}</li>
        <li><b>Mật khẩu:</b> ${password}</li>
        <li><b>Giới tính:</b> ${gender}</li>
        <li><b>Tình trạng hôn nhân:</b> ${married}</li>
       <li><b>So Thich:</b> ${hobbie}</li>
        <li><b>Quốc tịch:</b> ${country}</li>
        <li><b>Ghi chú:</b> ${note}</li>
    </ul>
</div>


</body>
</html>