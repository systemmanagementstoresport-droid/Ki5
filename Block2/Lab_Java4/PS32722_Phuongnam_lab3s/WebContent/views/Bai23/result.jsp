<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<style>
.div {
    text-align: center;
    margin: 0 auto;
    width: 600px;
    padding: 20px;
    background-color: #f9f9f9;
    border: 1px solid #ddd;
    border-radius: 8px;
    box-shadow: 0 0 10px rgba(0, 0, 0, 0.1);
}

h1 {
    color: #1C315E;
    margin-bottom: 20px;
}

.img-thumbnail {
    width: 200px;
    height: auto;
    border-radius: 8px;
    margin-bottom: 20px;
}

.content {
    margin-bottom: 10px;
}

h2 {
    color: #1C315E;
    font-size: 18px;
}

.success {
    color: #4CAF50;
    font-size: 18px;
    font-weight: bold;
}

.note {
    margin-top: 20px;
    margin-bottom: 20px;
}
img{
width: 150px;
height: 150px;
box-shadow: 0 0 10px green(0, 0, 0, 0.1);
}
b {
	color: red;
}
a{
text-decoration: none;
text-align: center;
}

</style>

</head>
<body>
<div class="div">
    <h1>Information</h1>
    <img src="/PS32722_Phuongnam_lab3s/files/${bean.photo_file}" class="img" alt="...">
    <div class="content">
        <div class="title-wrapper">
            <h2>Fullname: <b>${bean.fullname}</b> </h2>
            
        </div>
    </div>
    <div class="content">
        <div class="title-wrapper">
            <h2>Birthday: <b>${bean.birthday}</b></h2>
            
        </div>
    </div>
    <div class="content">
        <div class="title-wrapper">
            <h2>Gender:  <b>${bean.gender}</b></h2>
            
        </div>
    </div>
    <div class="content">
        <div class="title-wrapper">
            <h2>Married:  <b>${bean.married}</b></h2>
            
        </div>
    </div>
    <div class="content">
        <div class="title-wrapper">
            <h2>Country:  <b>${bean.country}</b></h2>
           
        </div>
    </div>
    <div class="content">
        <div class="title-wrapper">
            <h2>Hobbies: <b>${bean.hobbies}</b> </h2>
           
        </div>
    </div>
    <div class="content note">
        <div class="title-wrapper">
            <h2>Note:  <b>${bean.note}</b></h2>
            
        </div>
    </div>
    <a href="/PS32722_phuongnam_lab3/bai2">Quay lại trang trước</a>
</div>

</body>
</html>