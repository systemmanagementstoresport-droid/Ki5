<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1, shrink-to-fit=no">
<link rel="stylesheet" href="https://maxcdn.bootstrapcdn.com/bootstrap/4.0.0/css/bootstrap.min.css" integrity="sha384-Gn5384xqQ1aoWXA+058RXPxPg6fy4IWvTNh0E263XmFcJlSAwiGgFAW/dAiS6JXm" crossorigin="anonymous">
<title>Look up form</title>
<base href="/Lab6_NguyenThaiBinh_PS14048/" />
</head>
<body>
	<div class="container">	
	<h1 class="text-success text-center mt-4">
        Searching Favorite Videos By User
    </h1>
		<nav class="navbar navbar-light bg-light">
		  <form class="form-inline" method="POST">
		    <input class="form-control mr-sm-2" type="search" placeholder="Username?" aria-label="Search" name="userID">
		    <button class="btn btn-outline-success my-2 my-sm-0" type="submit" formaction="Lookup/search-userID">Search</button>
		    
		    <div class="input-group ml-3">
			    <div class="input-group-prepend">
			      <div class="input-group-text" id="btnGroupAddon">Username</div>
			    </div>
			    <input type="text" class="form-control" placeholder="Username" aria-label="Input group example" aria-describedby="btnGroupAddon" value ="${user.fullName}" readonly="readonly">
			  </div>
			 
			 <div class="input-group ml-3">
			    <div class="input-group-prepend">
			      <div class="input-group-text" id="btnGroupAddon">Email</div>
			    </div>
			    <input type="text" class="form-control" placeholder="Email" aria-label="Input group example" aria-describedby="btnGroupAddon" value ="${user.email}" readonly="readonly" style="width: 230px">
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
		  	<c:forEach var="item" items="${favorites}">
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
		    <input class="form-control mr-sm-2" type="search" placeholder="Video Title?" aria-label="Search" name="getTitle">
		    <button class="btn btn-outline-success my-2 my-sm-0" type="submit" formaction="Lookup/search-vid-title">Search</button>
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
		  	<c:forEach var="item" items="${favoritesByTitle}">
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
        Searching Users Love One favorite Video
    </h1>
		<nav class="navbar navbar-light bg-light">
		  <form class="form-inline" method="POST">
		    <input class="form-control mr-sm-2" type="search" placeholder="Video ID?" aria-label="Search" name="getVidID">
		    <button class="btn btn-outline-success my-2 my-sm-0" type="submit" formaction="Lookup/search-ppl-loved-vidID">Search</button>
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
		  	<c:forEach var="item" items="${pplLoveVids}">
		  	<c:set var="count" value="${count+1}" scope="request"/>
		  	<tr>
		      <th scope="row"><c:out value="${requestScope.count}"/></th>
		      <td>${item.userID}</td>
		      <td>${item.fullName}</td>
		      <td>${item.email}</td>
		      <td>${item.admin?'Admin':'User'}</td>
		    </tr>
		  	</c:forEach>

		  </tbody>
	</table>
	<hr />
	
	<h1 class="text-success text-center mt-4">
        Searching Favorite/Not Favorite Videos
    </h1>
    	<nav class="navbar navbar-light bg-light">
			<form class="form inline" method="POST" action="Classify/Favorite-or-Not" id="submitFavoriteNotFavorite">
				<div class="form-check form-check-inline">
				<input type="radio" class="form-check-input" id="favorite"
					name="favorite-or-Not" value="true" onclick="subtmitForm()"> <label for="favorite" class="form-check-label"
					
					>Favorite</label>
				</div>

				<div class="form-check form-check-inline">
				<input type="radio" class="form-check-input" id="not-favorite"
					name="favorite-or-Not" value="false" onclick="subtmitForm()"> <label for="not-favorite" class="form-check-label"
					
					>Not Favorite</label>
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
		  	<c:forEach var="item" items="${favoriteOrNot}">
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
<script type="text/javascript">
	function subtmitForm(){
		var ele = document.getElementsByName('favorite-or-Not');
		for (i  = 0; i< ele.length; i++) {
			if(ele[i].checked){
				document.getElementById("submitFavoriteNotFavorite").submit();
			}
		}

	}
</script>		
<script src="https://code.jquery.com/jquery-3.2.1.slim.min.js" integrity="sha384-KJ3o2DKtIkvYIK3UENzmM7KCkRr/rE9/Qpg6aAZGJwFDMVNA/GpGFF93hXpG5KkN" crossorigin="anonymous"></script>
<script src="https://cdnjs.cloudflare.com/ajax/libs/popper.js/1.12.9/umd/popper.min.js" integrity="sha384-ApNbgh9B+Y1QKtv3Rn7W3mgPxhU9K/ScQsAP7hUibX39j7fakFPskvXusvfa0b4Q" crossorigin="anonymous"></script>
<script src="https://maxcdn.bootstrapcdn.com/bootstrap/4.0.0/js/bootstrap.min.js" integrity="sha384-JZR6Spejh4U02d8jOt6vLEHfe/JQGiRRSQQxSfFWpi1MquVdAyjUar5+76PVCmYl" crossorigin="anonymous"></script>
</body>
</html>