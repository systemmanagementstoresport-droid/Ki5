<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1, shrink-to-fit=no">
<link rel="stylesheet" href="https://maxcdn.bootstrapcdn.com/bootstrap/4.0.0/css/bootstrap.min.css" integrity="sha384-Gn5384xqQ1aoWXA+058RXPxPg6fy4IWvTNh0E263XmFcJlSAwiGgFAW/dAiS6JXm" crossorigin="anonymous">
 
 <link rel="stylesheet" href="//code.jquery.com/ui/1.12.1/themes/base/jquery-ui.css">
  <link rel="stylesheet" href="/resources/demos/style.css">
  <script src="https://code.jquery.com/jquery-1.12.4.js"></script>
  <script src="https://code.jquery.com/ui/1.12.1/jquery-ui.js"></script>
  <script>
  $( function() {
    $( "#datepicker" ).datepicker();
  } );
  </script>
<title>Look up form Use @NamedQuery</title>
<base href="/Lab6_NguyenThaiBinh_PS14048/" />
</head>
<body>
	<div class="container">	
	<h1 class="text-success text-center mt-4">
        Searching Favorite Videos By User
    </h1>
		<nav class="navbar navbar-light bg-light">
		  <form class="form-inline" method="POST">
		    <input class="form-control mr-sm-2" type="search" placeholder="Username?" aria-label="Search" name="getUserID">
		    <button class="btn btn-outline-success my-2 my-sm-0" type="submit" formaction="ControllerBai3/find-By-UserID">Search</button>
		    
<!-- 		    <div class="input-group ml-3"> -->
<!-- 			    <div class="input-group-prepend"> -->
<!-- 			      <div class="input-group-text" id="btnGroupAddon">Username</div> -->
<!-- 			    </div> -->
<%-- 			    <input type="text" class="form-control" placeholder="Username" aria-label="Input group example" aria-describedby="btnGroupAddon" value ="${user.fullName}" readonly="readonly"> --%>
<!-- 			  </div> -->
			 
<!-- 			 <div class="input-group ml-3"> -->
<!-- 			    <div class="input-group-prepend"> -->
<!-- 			      <div class="input-group-text" id="btnGroupAddon">Email</div> -->
<!-- 			    </div> -->
<%-- 			    <input type="text" class="form-control" placeholder="Email" aria-label="Input group example" aria-describedby="btnGroupAddon" value ="${user.email}" readonly="readonly" style="width: 230px"> --%>
<!-- 			  </div> -->
		  </form>
		</nav>
    	<table class="table table-bordered table-hover mt-2 table-light">
		  <thead class="table-primary">
		    <tr>
		      <th scope="col">No</th>
		      <th scope="col">ID</th>
		      <th scope="col">Title</th>
		      <th scope="col">Views</th>
		      <th scope="col">Active</th>
		    </tr>
		  </thead>
		  <tbody>
		  	<c:set var="count" value="${0}" scope="request"/>
		  	<c:forEach var="item" items="${listVideoFound}">
		  	<c:set var="count" value="${count+1}" scope="request"/>
		  	<tr>
		      <th scope="row"><c:out value="${requestScope.count}"/></th>
		      <td>${item.videoID}</td>
		      <td>${item.title}</td>
		      <td>${item.views}</td>
		      <td>${item.active?'Yes':'No'}</td>
		    </tr>
		  	</c:forEach>

		  </tbody>
	</table>
	<hr />
	
	<h1 class="text-success text-center mt-4">
        Searching Videos By Titles
    </h1>
		<nav class="navbar navbar-light bg-light">
		  <form class="form-inline" method = "POST">
		    <input class="form-control mr-sm-2" type="search" placeholder="Video Title?" aria-label="Search" name="getVideoTitle">
		    <button class="btn btn-outline-success my-2 my-sm-0" type="submit" formaction="ControllerBai3/find-Vid-By-Title">Search</button>
		  </form>
		</nav>
    	<table class="table table-bordered table-hover mt-2 table-light">
		  <thead class="table-primary">
		    <tr>
		      <th scope="col">No</th>
		      <th scope="col">ID</th>
		      <th scope="col">Title</th>
		      <th scope="col">Views</th>
		      <th scope="col">Active</th>
		    </tr>
		  </thead>
		  <tbody>
		  	<c:set var="count" value="${0}" scope="request"/>
		  	<c:forEach var="item" items="${findByTitles}">
		  	<c:set var="count" value="${count+1}" scope="request"/>
		  	<tr>
		      <th scope="row"><c:out value="${requestScope.count}"/></th>
		      <td>${item.videoID}</td>
		      <td>${item.title}</td>
		      <td>${item.views}</td>
		      <td>${item.active?'Yes':'No'}</td>
		    </tr>
		  	</c:forEach>

		  </tbody>
	</table>
	<hr />
	
	<h1 class="text-success text-center mt-4">
        Searching Favorite Videos From Date A to Date B
    </h1>
		<nav class="navbar navbar-light bg-light">
		  <form class="form-inline" method="POST">
		    <input class="form-control mr-sm-2" type="date" placeholder="From date?" aria-label="Search" name="getMinDate" id="datepicker">
		    <input class="form-control mr-sm-2" type="date" placeholder="To date?" aria-label="Search" name="getMaxDate" id="datepicker">
		    <button class="btn btn-outline-success my-2 my-sm-0" type="submit" formaction="ControllerBai3/list-from-range">Search</button>
		  </form>
		</nav>
    	<table class="table table-bordered table-hover mt-2 table-light">
		  <thead class="table-primary">
		    <tr>
		      <th scope="col">No</th>
		      <th scope="col">Username</th>
		      <th scope="col">Fullname</th>
		      <th scope="col">Email</th>
		      <th scope="col">Role</th>
		    </tr>
		  </thead>
		  <tbody>
		  	<c:set var="count" value="${0}" scope="request"/>
		  	<c:forEach var="item" items="${listVidFromRange}">
		  	<c:set var="count" value="${count+1}" scope="request"/>
		  	<tr>
		      <th scope="row"><c:out value="${requestScope.count}"/></th>
		      <td>${item.videoID}</td>
		      <td>${item.title}</td>
		      <td>${item.views}</td>
		      <td>${item.active?'Yes':'No'}</td>
		    </tr>
		  	</c:forEach>

		  </tbody>
	</table>
	<hr />
	
	<h1 class="text-success text-center mt-4">
        Searching Favorite Videos For Specified Months
    </h1>
    	<nav class="navbar navbar-light bg-light">
			<form class="form inline" method="POST" action="ControllerBai3/get-Month-List" id="submitFavoriteNotFavorite">
				<div class="form-check form-check-inline">
				<input type="checkbox" class="form-check-input" id="month"
					name="months" value="1"/> <label for="" class="form-check-label"
					
					>1</label>
				</div>

				<div class="form-check form-check-inline">
				<input type="checkbox" class="form-check-input" id="month"
					name="months" value="2"/> <label for="month" class="form-check-label"
					>2</label>
				</div>
				
				<div class="form-check form-check-inline">
				<input type="checkbox" class="form-check-input" id="month"
					name="months" value="3"/> <label for="month" class="form-check-label"
					>3</label>
				</div>	
				
				<div class="form-check form-check-inline">
				<input type="checkbox" class="form-check-input" id="month"
					name="months" value="4"/> <label for="month" class="form-check-label"
					>4</label>
				</div>	
				
				<div class="form-check form-check-inline">
				<input type="checkbox" class="form-check-input" id="month"
					name="months" value="5"/> <label for="month" class="form-check-label"
					>5</label>
				</div>	
				
				<div class="form-check form-check-inline">
				<input type="checkbox" class="form-check-input" id="month"
					name="months" value="6"/> <label for="month" class="form-check-label"
					>6</label>
				</div>	
				
				<div class="form-check form-check-inline">
				<input type="checkbox" class="form-check-input" id="month"
					name="months" value="7"/> <label for="month" class="form-check-label"
					>7</label>
				</div>	
				
				<div class="form-check form-check-inline">
				<input type="checkbox" class="form-check-input" id="month"
					name="months" value="8"/> <label for="month" class="form-check-label"
					>8</label>
				</div>	
				
				<div class="form-check form-check-inline">
				<input type="checkbox" class="form-check-input" id="month"
					name="months" value="9"/> <label for="month" class="form-check-label"
					>9</label>
				</div>	
				
				<div class="form-check form-check-inline">
				<input type="checkbox" class="form-check-input" id="month"
					name="months" value="10"/> <label for="month" class="form-check-label"
					>10</label>
				</div>	
				
				<div class="form-check form-check-inline">
				<input type="checkbox" class="form-check-input" id="month"
					name="months" value="11"/> <label for="month" class="form-check-label"
					>11</label>
				</div>	
				
				<div class="form-check form-check-inline">
				<input type="checkbox" class="form-check-input" id="month"
					name="months" value="12"/> <label for="month" class="form-check-label"
					>12</label>
				</div>
				
				<div class="form-check form-check-inline">
				<button class="btn btn-primary">Search</button>
				</div>		
			</form>
    	</nav>
		
    	<table class="table table-bordered table-hover mt-2 table-light">
		  <thead class="table-primary">
		    <tr>
		      <th scope="col">No</th>
		      <th scope="col">ID</th>
		      <th scope="col">Title</th>
		      <th scope="col">Views</th>
		      <th scope="col">Active</th>
		    </tr>
		  </thead>
		  <tbody>
		  	<c:set var="count" value="${0}" scope="request"/>
		  	<c:forEach var="item" items="${listVidByMonths}">
		  	<c:set var="count" value="${count+1}" scope="request"/>
		  	<tr>
		      <th scope="row"><c:out value="${requestScope.count}"/></th>
		      <td>${item.videoID}</td>
		      <td>${item.title}</td>
		      <td>${item.views}</td>
		      <td>${item.active?'Yes':'No'}</td>
		    </tr>
		  	</c:forEach>

		  </tbody>
	</table>
	<hr />
	</div>
<script src="https://code.jquery.com/jquery-3.2.1.slim.min.js" integrity="sha384-KJ3o2DKtIkvYIK3UENzmM7KCkRr/rE9/Qpg6aAZGJwFDMVNA/GpGFF93hXpG5KkN" crossorigin="anonymous"></script>
<script src="https://cdnjs.cloudflare.com/ajax/libs/popper.js/1.12.9/umd/popper.min.js" integrity="sha384-ApNbgh9B+Y1QKtv3Rn7W3mgPxhU9K/ScQsAP7hUibX39j7fakFPskvXusvfa0b4Q" crossorigin="anonymous"></script>
<script src="https://maxcdn.bootstrapcdn.com/bootstrap/4.0.0/js/bootstrap.min.js" integrity="sha384-JZR6Spejh4U02d8jOt6vLEHfe/JQGiRRSQQxSfFWpi1MquVdAyjUar5+76PVCmYl" crossorigin="anonymous"></script>
</body>
</html>