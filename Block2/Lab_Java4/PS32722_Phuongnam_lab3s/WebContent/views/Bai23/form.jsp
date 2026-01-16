<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Add</title>
</head>
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.2.3/dist/css/bootstrap.min.css"
	rel="stylesheet"
	integrity="sha384-rbsA2VBKQhggwzxH7pPCaAqO46MgnOM80zW1RWuH61DGLwZJEdK2Kadq2F9CUG65"
	crossorigin="anonymous">
	<style>
body {
    text-align: center;
}

form {
    width: 680px;
    height: 580px;
    margin: 2rem auto;
    padding: 2rem;
    border: 1px solid gray;
    border-radius: 1rem;
    box-shadow: 5px 5px 20px orange;
}

h1 {
    color: #1C315E;
    margin: 2rem 0;
}

.input-group-text {
    color: #E6E2C3;
    background: #88A47C;
}

.form-control {
    color: black;
    background: white;
}

.wrap {
    display: flex;
    align-items: center;
    justify-content: center;
}

.button {
    min-width: 200px;
    min-height: 40px;
    font-family: 'Nunito', sans-serif;
    font-size: 22px;
    text-transform: uppercase;
    letter-spacing: 1.3px;
    font-weight: 700;
    color: #313133;
    background: orange;
    background: linear-gradient(90deg, rgba(129,230,217,1) 0%, rgba(79,209,197,1) 100%);
    border: none;
    border-radius: 1000px;
    box-shadow: 12px 12px 24px rgba(79,209,197,.64);
    transition: all 0.3s ease-in-out 0s;
    cursor: pointer;
    outline: none;
    position: relative;
    padding: 10px;
}

button::before {
    content: '';
    border-radius: 1000px;
    min-width: calc(200px + 12px);
    min-height: calc(40px + 12px);
    border: 6px solid #00FFCB;
    box-shadow: 0 0 60px rgba(0,255,203,.64);
    position: absolute;
    top: 50%;
    left: 50%;
    transform: translate(-50%, -50%);
    opacity: 0;
    transition: all .3s ease-in-out 0s;
}

.button:hover, .button:focus {
    color: orange;
    transform: translateY(-6px);
}

button:hover::before, button:focus::before {
    opacity: 1;
}

button:hover::after, button:focus::after {
    animation: none;
    display: none;
}

@keyframes ring {
    0% {
        width: 30px;
        height: 30px;
        opacity: 1;
    }
    100% {
        width: 200px;
        height: 200px;
        opacity: 0;
    }
}

.item {
    display: flex;
    margin-left: 0.5rem;
    font-size: 20px;
}

.item2 {
    margin-left: 6rem;
}

.radio {
    margin-left: 0.2rem;
}

.selectdiv {
    position: relative;
    display: flex;
    width: 100%;
    margin: 0.3rem 0;
}

select::-ms-expand {
    display: none;
}

.selectdiv:after {
    content: '<>';
    font: 17px "Consolas", monospace;
    color: #1C315E;
    -webkit-transform: rotate(90deg);
    -moz-transform: rotate(90deg);
    -ms-transform: rotate(90deg);
    transform: rotate(90deg);
    right: 11px;
    top: 18px;
    padding: 0 0 2px;
    border-bottom: 1px solid #999;
    position: absolute;
    pointer-events: none;
}

.selectdiv select {
    -webkit-appearance: none;
    -moz-appearance: none;
    appearance: none;
    color: black;
    background: white;
    width: 100%;
    height: 50px;
    border-radius: 0.5rem;
    margin: 5px 0px;
    padding: 0px 24px;
    font-size: 16px;
    line-height: 1.75;
    border: 1px solid #cccccc;
}

.note {
    margin-top: 0.5rem;
    margin-bottom: 2.5rem;
}
.prev {
    text-align: center;
    margin-top: 20px;
}

.prev a {
    display: inline-block;
    padding: 10px 20px;
    font-size: 18px;
    font-weight: bold;
    text-decoration: none;
    color: #1C315E;
    border: 2px solid #1C315E;
    border-radius: 5px;
    transition: background-color 0.3s, color 0.3s, transform 0.3s;
}

.prev a:hover {
    background-color: #1C315E;
    color: white;
}
a{
text-decoration: none;
text-align: center;
}



	</style>
<body>
	<h1>Information of staff</h1>
	<form action="/PS32722_Phuongnam_lab3s/bai2" method="post" enctype="multipart/form-data">
		<div class="input-group mb-3">
			<span class="input-group-text" id="basic-addon1">Fullname </span> 
			<input name="fullname"
				type="text" class="form-control" placeholder=""
				aria-label="Username" aria-describedby="basic-addon1">
		</div>
		<div class="input-group mb-3">
		  <input type="file" name="photo_file" class="form-control" id="inputGroupFile02">
		  <label class="input-group-text" for="inputGroupFile02">Image</label>
		</div>
		<div class="input-group mb-3">
			<span class="input-group-text" id="basic-addon1">Birthday </span> 
			<input name="birthday"
				type="date" class="form-control" placeholder=""
				aria-label="Username" aria-describedby="basic-addon1">
		</div>
		<div class="item">
			<div class="item_item">
				<label class="label">Gender: </label>
		        <input class="radio" type="radio" id="checkbox-circle1" name="gender" value="Nam">
		        <label for="checkbox-circle1">Nam</label>
		        <input class="radio" type="radio" id="checkbox-circle1" name="gender" value="Nữ">
		        <label for="checkbox-circle1">Nữ</label>
			</div> 
			<div class="item_item item2">
		        <input type="checkbox" id="checkbox-circle1" name="married">
		        <label for="checkbox-circle1">Married ?</label>
			</div> 
	    </div>
	    <div class="selectdiv">
	      <select name="country">
	          <option selected> Country </option>
	          <option value="Vietnamese">Vietnamese</option>
	          <option value="United States">United States</option>
	          <option value="United Kingdom">United Kingdom</option>
	      </select>
		</div>
		<div class="item">
			<div class="item_item">
				<label class="label">Hobbies: </label>
		        <input class="radio" type="checkbox" id="checkbox-circle1" name="hobbies" value="Đọc sách">
		        <label for="checkbox-circle1">Đọc sách</label>
		        <input class="radio" type="checkbox" id="checkbox-circle1" name="hobbies" value="Xem Phim">
		        <label for="checkbox-circle1">Xem Phim</label>
		        <input class="radio" type="checkbox" id="checkbox-circle1" name="hobbies" value="Nghe Nhạc">
		        <label for="checkbox-circle1">Nghe Nhạc</label>
		        <input class="radio" type="checkbox" id="checkbox-circle1" name="hobbies" value="Khác">
		        <label for="checkbox-circle1">Khác</label>
			</div> 
	    </div>
	    <div class="input-group note">
		  <span class="input-group-text">Notes</span>
		  <textarea name="note" class="form-control" aria-label="With textarea"></textarea>
		</div>
		<div class="wrap">
		  <button type="submit" class="button">Add</button>
		</div>
		<div class="prev">
			<a href="/PS32722_Phuongnam_lab3s">trang chủ</a>
			</div>
	</form>
	
</body>
</html>