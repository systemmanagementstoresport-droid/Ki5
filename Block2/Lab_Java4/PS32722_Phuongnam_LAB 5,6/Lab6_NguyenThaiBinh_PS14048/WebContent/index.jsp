<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<link href="//maxcdn.bootstrapcdn.com/bootstrap/4.1.1/css/bootstrap.min.css" rel="stylesheet" id="bootstrap-css">
<script src="//maxcdn.bootstrapcdn.com/bootstrap/4.1.1/js/bootstrap.min.js"></script>
<script src="//cdnjs.cloudflare.com/ajax/libs/jquery/3.2.1/jquery.min.js"></script>
<!------ Include the above in your HEAD tag ---------->

<link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/4.7.0/css/font-awesome.min.css">
<title>Insert title here</title>
<style type="text/css">
	.icon-btn{
   	align-content:center;
    background:#f5f5f5;
}

button{
    margin:5px;
}

.btn-gradient {    
    width:40%;
    position: relative;
    display: inline-block;
    left:-20px;
    background: rgba(0, 0, 0, 0.15);
    border-top-right-radius: 60px;
    padding: 8px 24px 8px 16px;
    box-shadow: 2px 0px 0px 0px rgba(78, 72, 72, 0.4);
}

.btn-green{
    font-size:23px;
    padding:0px 20px;
    color: #fff;
    background-color: #47a447;
    border:none;
    justify-content: center;
    align-items: center;
    display: flex;
    width:270px;
}

.btn-pink{
    font-size:23px;
    padding:0px 20px;
    color: #fff;
    background-color: #f11350;
    border:none;
    justify-content: center;
    align-items: center;
    display: flex;
    width:270px;
}

.btn-facebook{
    font-size:23px;
    padding:0px 20px;
    color: #fff;
    background-color: #5863db;
    border:none;
    justify-content: center;
    align-items: center;
    display: flex;
    width:270px;
}

.btn-instagram{
    font-size:23px;
    padding:0px 15px;
    color: #fff;
    background-color: #cb31d7;
    border:none;
    justify-content: center;
    align-items: center;
    display: flex;
    width:270px;
}

.btn-twitter{
    font-size:23px;
    padding:0px 20px;
    color: #fff;
    background-color: #58cadb;
    border:none;
    justify-content: center;
    align-items: center;
    display: flex;
    width:270px;
}

.btn-google{
    font-size:23px;
    padding:0px 20px;
    color: #fff;
    background-color: #f06262;
    border:none;
    justify-content: center;
    align-items: center;
    display: flex;
    width:270px;
}

.btn-github{
    font-size:23px;
    padding:0px 20px;
    color: #fff;
    background-color: #5a5a5a;
    border:none;
    justify-content: center;
    align-items: center;
    display: flex;
    width:270px;
}

.btn-behance{
    font-size:23px;
    padding:0px 20px;
    color: #fff;
    background-color: #0069ff;
    border:none;
    justify-content: center;
    align-items: center;
    display: flex;
    width:270px;
}

.btn-dribbble{
    font-size:23px;
    padding:0px 20px;
    color: #fff;
    background-color: #f0709f;
    border:none;
    justify-content: center;
    align-items: center;
    display: flex;
    width:270px;
}

.btn-linkedin{
    font-size:23px;
    padding:0px 20px;
    color: #fff;
    background-color: #0074af;
    border:none;
    justify-content: center;
    align-items: center;
    display: flex;
    width:270px;
}

.btn-pinterest{
    font-size:23px;
    padding:0px 20px;
    color: #fff;
    background-color: #c41f26;
    border:none;
    justify-content: center;
    align-items: center;
    display: flex;
    width:270px;
}

.btn-snapchat{
    font-size:23px;
    padding:0px 20px;
    color: #fff;
    background-color: #fffc01;
    border:none;
    justify-content: center;
    align-items: center;
    display: flex;
    width:270px;
}

.btn-text{
    width:60%;
}

.btn-gradient i{
  font-size:30px;
  display:flex;
  justify-content:center;
  align-items:center;
}
</style>
</head>

<body class="">
	<h2 class="text-center mx-auto mt-5">Danh sách các bài Lab 6</h2>
	<div class="container mx-auto d-flex justify-content-center" >
	<div class="row border border-white d-flex justify-content-center mt-5 bg-dark pt-2" >
		 <div class="col">
    	<div class="row d-flex justify-content-center " style="width: 560px">
    		<h3 class="text-white">Management Console Bài 2</h3>
    	</div>
    	<div class="row" style="width: 560px">
    	
	    <form action="Controller_User">
	    	<button class="btn-green">
		      <span class="btn-gradient">
		        <i class="fa fa-address-card"></i>
		      </span>
		      <span class="btn-text">Account</span>
		    </button>
	    </form>
    
	    <form action="Controller_Video">
	    	<button class="btn-pink">
		      <span class="btn-gradient">
		        <i class="fa fa-youtube-play"></i>
		      </span>
		      <span class="btn-text">Video</span>
		    </button>
	    </form>
    </div>
    
	<div class="row" style="width: 560px">
		<form action="Controller_Report">
			<button class="btn-facebook">
		      <span class="btn-gradient">
		        <i class="fa fa-line-chart"></i>
		      </span>
		      <span class="btn-text">Report</span>
		    </button>
		</form>
    
	   <form action="Controller_LookUp">
		   	<button class="btn-instagram">
		     <span class="btn-gradient">
		       <i class="fa fa-search"></i>
		     </span>
		     <span class="btn-text">Look up</span>
		   </button>  
	   </form>
	</div>
    
    </div>
	
	
	</div>
   
	<hr>
	<div class="row border border-white d-flex justify-content-center mt-5 bg-dark pt-2" >
		 <div class="col">
    	<div class="row d-flex justify-content-center " style="width: 560px">
    		<h3 class="text-white">Management Console Bài 3 + 4</h3>
    	</div>
    	<div class="row" style="width: 560px">
    	
	    <form action="Controller_User">
	    	<button class="btn-green">
		      <span class="btn-gradient">
		        <i class="fa fa-address-card"></i>
		      </span>
		      <span class="btn-text">Account</span>
		    </button>
	    </form>
    
	    <form action="Controller_Video">
	    	<button class="btn-pink">
		      <span class="btn-gradient">
		        <i class="fa fa-youtube-play"></i>
		      </span>
		      <span class="btn-text">Video</span>
		    </button>
	    </form>
    </div>
    
	<div class="row" style="width: 560px">
		<form action="Controller_Report_Bai4">
			<button class="btn-facebook">
		      <span class="btn-gradient">
		        <i class="fa fa-line-chart"></i>
		      </span>
		      <span class="btn-text">Report(New)</span>
		    </button>
		</form>
    
	   <form action="Controller_Lookup_Bai3">
		   	<button class="btn-instagram">
		     <span class="btn-gradient">
		       <i class="fa fa-search"></i>
		     </span>
		     <span class="btn-text">Look up(New)</span>
		   </button>  
	   </form>
	</div>
    
    </div>
	
	
	</div>
	
	</div>

</body>
</html>