<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="utf-8">
<script
	src="https://ajax.googleapis.com/ajax/libs/jquery/3.3.1/jquery.min.js"></script>

<style type="text/css">
#success1 {
	animation: hideAnimation 0s ease-in 2s;
	animation-fill-mode: forwards;
}

#error1 {
	animation: hideAnimation 0s ease-in 2s;
	animation-fill-mode: forwards;
}

#error2 {
	animation: hideAnimation 0s ease-in 2s;
	animation-fill-mode: forwards;
}

@
keyframes hideAnimation {to { visibility:hidden;
	width: 0;
	height: 0;
}

}
.testColor2 {
	color: red;
	align: center
}

.testColor1 {
	color: green;
}
</style>
</head>
<body>
	<jsp:include page="userheader.jsp"></jsp:include>
	<div class="container" style="padding-top: 20px; padding-bottom: 50px;">
	<c:if test="${user.message.equals('success')}">

			<div class="alert alert-success alert-dismissible fade show">
				<button type="button" class="btn-close" data-bs-dismiss="alert"></button>
				<strong>Success! User created</strong>
			</div>
		</c:if>

		<c:if test="${user.message.equals('fail')}">
			<div class="alert alert-danger alert-dismissible fade show">
				<button type="button" class="btn-close" data-bs-dismiss="alert"></button>
				<strong>There is issue while create user. Please contact to
					support!!</strong>
			</div>
		</c:if>

		<c:if test="${user.message.equals('validation')}">
			<div class="alert alert-danger alert-dismissible fade show">
				<button type="button" class="btn-close" data-bs-dismiss="alert"></button>
				<strong>Username Already exist. Please enter other
					username!!</strong>
			</div>
		</c:if>
		<div class="alert alert-warning" role="alert">
			<h4>Add User</h4>
		</div>

		<form:form action="addUser" method="post" modelAttribute="user"
			class="form-horizontal">

			<div class="mb-3 row">
				<label for="text" class="col-sm-2 col-form-label">Name</label>
				<div class="col-sm-3">
					<form:input type="text" path="name" placeholder="Name"
						required="required" class="form-control" />
				</div>
			</div>

			<div class="mb-3 row">
				<label for="text" class="col-sm-2 col-form-label">Username</label>
				<div class="col-sm-3">
					<form:input type="text" path="username" placeholder="username"
						required="required" class="form-control" />
				</div>
			</div>

			<div class="mb-3 row">
				<label for="text" class="col-sm-2 col-form-label">Password</label>
				<div class="col-sm-3">
					<form:input type="password" path="password" placeholder="Password"
						required="required" class="form-control" />
				</div>
			</div>

			<div class="mb-3 row">
				<label for="text" class="col-sm-2 col-form-label">Contact</label>
				<div class="col-sm-3">
					<form:input type="text" path="contact" placeholder="Contact"
						required="required" class="form-control" />
				</div>
			</div>

			<div class="mb-3 row">
				<label for="text" class="col-sm-2 col-form-label">Employee
					Id</label>
				<div class="col-sm-3">
					<form:input type="text" path="employeeId" placeholder="Employee Id"
						required="required" class="form-control" />
				</div>

			</div>

			<div class="mb-3 row">
				<label class="col-sm-2 control-label" for="inputWarning">Role</label>
				<div class="col-sm-5">
					<form:select path="role" class="form-control">
						<form:option value="as" label="Add Stock User" />
						<form:option value="ds" label="Dispatch Stock User" />
						<form:option value="a,as,ds" label="Admin" />
						<form:option value="sa,a,as,ds" label="Super Admin" />
					</form:select>
				</div>
			</div>

			<div class="mb-3 row">
				<form:button class="btn btn-primary">Add User</form:button>
			</div>
		</form:form>
	</div>
</body>
</html>
