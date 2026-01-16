<%@ page language="java" pageEncoding="utf-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib uri="http://java.sun.com/jstl/fmt_rt" prefix="fmt"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="utf-8">
<title>Insert title here</title>
</head>
<body>
	<%-- 

 --%>
	<h1>FPT POLYTECHNIC</h1>
	<hr>

	<fmt:setLocale value="${sessionScope.lang}" scope="request" />
	<fmt:setBundle basename="global" scope="request" />

	<c:url var="home" value="/home" />
	<a href="${home}/index"><fmt:message key="menu.home" /></a>
	<a href="${home}/about"><fmt:message key="menu.about" /></a>
	<a href="${home}/contact"><fmt:message key="menu.contact" /></a>
	<hr>
	<a href="?lang=vi">Tiếng Việt</a>
	<a href="?lang=en">English</a>

	<jsp:include page="${view}" />


	<hr>
	<div>&copy: 2020</div>
</body>
</html>