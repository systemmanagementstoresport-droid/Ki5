<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Kết quả_UploadFiles</title>
</head>
<body>
<style>
/* CSS cho form */
.form-container {
    max-width: 600px; /* Đặt chiều rộng tối đa của form */
    margin: 0 auto; /* Căn giữa form trong trang */
    padding: 20px; /* Khoảng cách bên trong form */
    border: 1px solid #ccc; /* Đặt border */
    border-radius: 10px; /* Đặt border radius */
    box-shadow: 3px 3px 20px orange; /* Áp dụng hiệu ứng drop shadow */
}

h3 {
    margin-top: 20px; /* Khoảng cách phía trên tiêu đề */
    font-size: 18px; /* Kích thước font cho tiêu đề */
    color: #333; /* Màu chữ */
}

img {
    display: block; /* Hiển thị ảnh dưới dạng block */
    margin-top: 10px; /* Khoảng cách phía trên ảnh */
}

a.download-link {
    display: inline-block; /* Hiển thị như block element */
    padding: 8px 16px; /* Khoảng cách bên trong button */
    background-color: #007bff; /* Màu nền */
    color: #fff; /* Màu chữ */
    text-decoration: none; /* Bỏ gạch chân */
    border-radius: 4px; /* Độ cong viền */
    margin-top: 10px; /* Khoảng cách phía trên nút */
}

a.download-link:hover {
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
img {
    display: block; /* Hiển thị ảnh dưới dạng block */
    margin-top: 10px; /* Khoảng cách phía trên ảnh */
    max-width: 100%; /* Đảm bảo ảnh không vượt quá chiều rộng của container */
    box-shadow: 3px 3px 20px green; /* Áp dụng hiệu ứng drop shadow */
}
.doc{
color: red;
}
</style>

	<body>
	  <div class="form-container">
	        <form action="/PS32722_Phuongnam_lab3s/bai1" method="post" enctype="multipart/form-data">
	            <h3>Hình: <span class="doc">${img.name}</span></h3>
	            <img src="/PS32722_Phuongnam_lab3s/files/${img.name}" height="100">
	            <h3> Tài liệu: <span class="doc">${doc.name}</span></h3>
	            <a href="/PS32722_Phuongnam_lab3s/files/${doc.name} " class="download-link">Tải về</a>
	             <a href="/PS32722_Phuongnam_lab3s/bai1" class=button>Quay về trang trước</a>
	        </form>
	    </div>

</body>
</html>