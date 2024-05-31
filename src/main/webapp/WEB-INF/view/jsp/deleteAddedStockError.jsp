<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
	
<!DOCTYPE html>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
</head>
<body>
	<jsp:include page="userheader.jsp" />
	<div class="container" style="padding-top: 10px; padding-bottom: 10px;">
		<div class="alert alert-danger alert-dismissible fade show">
			<button type="button" class="btn-close" data-bs-dismiss="alert"></button>
			<strong>The added stock which you are trying to remove has been dispatched. So we can not delete the added stock now. 
			Kindly delete first dispatch entry of same or more weight then you can delete this added stock.
			</strong>
		</div>
	</div>



</body>
</html>
