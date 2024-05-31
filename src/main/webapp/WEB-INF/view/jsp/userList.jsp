<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib prefix="display" uri="http://displaytag.sf.net"%>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Chocotown User</title>
<meta name="viewport" content="width=device-width, initial-scale=1">
<style type="text/css">
#test {
	color: red
}
</style>
</head>
<body>
	<jsp:include page="userheader.jsp"></jsp:include>
	<h3 align="center"></h3>
	<div style="width: 90%; margin-left: auto; margin-right: auto;">
		<div class="alert alert-warning" role="alert">
			<h4>Chocotown User Management</h4>
		</div>
		<%
		if (request.getParameter("key") != null) {
		%>
		<div class="alert alert-danger alert-dismissible fade show">
			<button type="button" class="btn-close" data-bs-dismiss="alert"></button>
			<strong> <%
 out.println("you can not delete our own user");
 %>
			</strong>
		</div>
		<%
		}
		%>



		<display:table name="${users}" pagesize="10" uid="objListFormInfo"
			requestURI="userList" class="table table-striped" export="false"
			style="width:80%; border: 2px solid #cccccc; ">

			<display:column property="name" title="Name" />

			<display:column property="username" title="Username" />

			<display:column property="password" title="Password" />

			<display:column property="role" title="User Role" />

			<display:column property="contact" title="Contact" />

			<display:column property="employeeId" title="Employee Id" />

			<display:column property="sIsActive" title="Active" />

			<display:column title="Edit User" media="html">
				<a href="editUser?username=${objListFormInfo.id}">Edit</a>
			</display:column>

			<display:column title="Delete User" media="html">
				<a href="deleteUser?username=${objListFormInfo.id}"
					onclick="callApi(${objListFormInfo.id},event)">Delete</a>
			</display:column>

		</display:table>
	</div>
</body>
<script>
function callApi(stockId, event){
	var answer = confirm('Are you sure that you want to delete ?');
	  if (!answer) {
		  event.preventDefault();
	  }else
		  event.submit(event);
}
</script>
</html>