<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>    
<%@ taglib  uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>    
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1, shrink-to-fit=no">
<link rel="stylesheet" href="https://maxcdn.bootstrapcdn.com/bootstrap/4.0.0/css/bootstrap.min.css" integrity="sha384-Gn5384xqQ1aoWXA+058RXPxPg6fy4IWvTNh0E263XmFcJlSAwiGgFAW/dAiS6JXm" crossorigin="anonymous">
<title>Report</title>
<base href="/Lab6_NguyenThaiBinh_PS14048/" />
</head>
<body>
	<div class="container">
		<h1 class="text-success text-center mt-4">
        Report Data
    </h1>

    	<table class="table table-bordered table-hover mt-2 table-light">
		  <thead class="table-primary">
		    <tr>
		      <th scope="col">No</th>
		      <th scope="col">Title</th>
		      <th scope="col">Favorite Count</th>
		      <th scope="col">Newest Date</th>
		      <th scope="col">Oldest Date</th>
		    </tr>
		  </thead>
		  <tbody>
		  	<c:set var="count" value="${0}" scope="request"/>
		  	<c:forEach var="item" items="${report}">
		  	<c:set var="count" value="${count+1}" scope="request"/>
		  	<tr>
		      <th scope="row"><c:out value="${requestScope.count}"/></th>
		      <td>${item.group}</td>
		      <td>${item.likes}</td>
		      <td><fmt:formatDate value="${item.newest}" pattern="dd-MM-yyyy" /></td>
		      
		      <td><fmt:formatDate value="${item.oldest}" pattern="dd-MM-yyyy" /></td>
		    </tr>
		  	</c:forEach>

		  </tbody>
	</table>
	</div>
<script src="https://code.jquery.com/jquery-3.2.1.slim.min.js" integrity="sha384-KJ3o2DKtIkvYIK3UENzmM7KCkRr/rE9/Qpg6aAZGJwFDMVNA/GpGFF93hXpG5KkN" crossorigin="anonymous"></script>
<script src="https://cdnjs.cloudflare.com/ajax/libs/popper.js/1.12.9/umd/popper.min.js" integrity="sha384-ApNbgh9B+Y1QKtv3Rn7W3mgPxhU9K/ScQsAP7hUibX39j7fakFPskvXusvfa0b4Q" crossorigin="anonymous"></script>
<script src="https://maxcdn.bootstrapcdn.com/bootstrap/4.0.0/js/bootstrap.min.js" integrity="sha384-JZR6Spejh4U02d8jOt6vLEHfe/JQGiRRSQQxSfFWpi1MquVdAyjUar5+76PVCmYl" crossorigin="anonymous"></script>
</body>
</html>