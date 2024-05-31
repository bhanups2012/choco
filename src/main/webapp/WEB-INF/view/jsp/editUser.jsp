<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="utf-8">
<style type="text/css">
#weight {
	width: 200px;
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
	<jsp:include page="userheader.jsp" />

	<div class="container" style="padding-top: 20px; padding-bottom: 50px;">
		<c:if test="${user.message.equals('success')}">
			<div class="alert alert-success" id="stock_added">
				<strong>Success!</strong> User Edit successfully!!
			</div>
			<span class="testColor1"></span>
		</c:if>
		<c:if test="${user.message.equals('fail')}">
			<div class="alert alert-danger" id="login_error">
				<strong>Danger!</strong> There is issue while Edit user. Please
				contact to support!
			</div>
		</c:if>

		<div class="alert alert-warning" role="alert">
			<h4>Edit User</h4>
		</div>

		<form:form action="editUser?key=${user.username}" method="post"
			modelAttribute="user" class="form-horizontal">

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
				<label for="text" class="col-sm-2 col-form-label">password</label>
				<div class="col-sm-3">
					<form:input type="password" path="password" placeholder="password"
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
				<form:button class="btn btn-primary">Edit User</form:button>
			</div>
		</form:form>
	</div>
</body>
</html>
