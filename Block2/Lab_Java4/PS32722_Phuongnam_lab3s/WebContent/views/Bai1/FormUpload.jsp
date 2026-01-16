<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Bai1_UploadFiles</title>
<style>
body {
    font-family: Arial, sans-serif; /* Thiết lập font chữ */
    margin: 0; /* Xóa margin */
    padding: 0; /* Xóa padding */ 
}

form {
    max-width: 600px; /* Đặt chiều rộng tối đa của form */
    margin: 50px auto; /* Canh giữa form */
    padding: 20px; /* Khoảng cách bên trong form */
    border: 1px solid #ccc; /* Đặt border */
    border-radius: 10px; /* Đặt border radius */
    box-shadow: 3px 3px 20px orange; /* Áp dụng hiệu ứng drop shadow */
    
}

h2 {
    margin-top: 0; /* Xóa khoảng cách trên đầu tiêu đề */
    color: #333; /* Màu chữ cho tiêu đề */
}

input[type="file"] {
    margin-bottom: 10px; /* Khoảng cách dưới input file */
    display: inline-block; /* Hiển thị như block element */
    padding: 8px 10px; /* Đặt padding cho button */
    background-color: gray; /* Màu nền */
    color: white; /* Màu chữ */
    text-decoration: none; /* Bỏ gạch chân */
    border: none; /* Không có border */
    border-radius: 5px; /* Đặt border radius */
    cursor: pointer; /* Biến con trỏ thành bàn tay khi di chuyển qua button */
    margin-top: 10px; /* Khoảng cách giữa các button */
}

button {
    width: 100%; /* Đặt chiều rộng cho button bằng 100% */
    padding: 10px; /* Đặt padding cho button */
    background-color: #007bff; /* Màu nền */
    color: #fff; /* Màu chữ */
    border: none; /* Không có border */
    border-radius: 5px; /* Đặt border radius */
    cursor: pointer; /* Biến con trỏ thành bàn tay khi di chuyển qua button */
}

a{
    text-decoration: none;
    text-align: center;
}

button:hover {
    background-color: #0056b3; /* Màu nền khi di chuột qua */
}

a.button {
    display: inline-block; /* Hiển thị như block element */
    padding: 8px 30px; /* Đặt padding cho button */
    background-color: gold; /* Màu nền */
    color: white; /* Màu chữ */
    text-decoration: none; /* Bỏ gạch chân */
    border: none; /* Không có border */
    border-radius: 5px; /* Đặt border radius */
    cursor: pointer; /* Biến con trỏ thành bàn tay khi di chuyển qua button */
    margin-top: 10px; /* Khoảng cách giữa các button */
}
</style>
</head>
<body>
<form action="/PS32722_Phuongnam_lab3s/bai1" method="post" enctype="multipart/form-data">
    <h2>Hình Ảnh: </h2>
    <input type="file" name="photo_file"><br>
    <h2>Tài Liệu: </h2>
    <input type="file" name="doc_file"><br>
    <hr>
    <button>Upload</button>
    <a href="/PS32722_Phuongnam_lab3s" class=button>Quay về trang chính</a>
</form>
</body>
</html>
