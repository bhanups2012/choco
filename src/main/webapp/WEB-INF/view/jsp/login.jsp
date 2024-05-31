<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ page import="choco.model.Session"%>
<!DOCTYPE html>
<html lang="en">
<head>
<style type="text/css">
.navbar>.container, .navbar>.container-fluid, .navbar>.container-lg,
	.navbar>.container-md, .navbar>.container-sm, .navbar>.container-xl,
	.navbar>.container-xxl {
	background: cornflowerblue !important;
}

#login_error {
	animation: hideAnimation 0s ease-in 5s;
	animation-fill-mode: forwards;
}

@
keyframes hideAnimation {to { visibility:hidden;
	width: 0;
	height: 0;
}
</style>
<meta charset="utf-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Chocotown System</title>
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css"
	rel="stylesheet">
<link rel="stylesheet"
	href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.5.0/font/bootstrap-icons.css">
<script
	src="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/js/bootstrap.bundle.min.js"></script>
</head>
<body>
	<div class="m-4">
		<nav class="navbar navbar-expand-lg navbar-light bg-light"
			style="background: cornflowerblue !important;">
			<div class="container-fluid">
				<a href="login" class="navbar-brand"
					style="color: black; color: bold">ChocoTown</a>
				<button type="button" class="navbar-toggler"
					data-bs-toggle="collapse" data-bs-target="#navbarCollapse">
					<span class="navbar-toggler-icon"></span>
				</button>
				<div class="collapse navbar-collapse justify-content-between"
					id="navbarCollapse">
					<div class="navbar-nav">
						<a href="/" class="nav-item nav-link" style="color: black">Login</a>
					</div>
				</div>
			</div>
		</nav>
	</div>

	<div class="row">
		<div class="mx-auto col-10 col-md-8 col-lg-6">
			<div class="form-group">
				<form:form action="login" modelAttribute="user">
					<div class="imgcontainer">
						<h2>Chocotown Login</h2>
					</div>
					<c:if
						test="${user.message.equals('Username and password is incorrect!!')}">
						<div class="alert alert-danger alert-dismissible fade show">
							<button type="button" class="btn-close" data-bs-dismiss="alert"></button>
							<strong>${user.message}</strong>
						</div>
					</c:if>

					<div class="mb-3 row">
						<label class="col-sm-2 control-label" for="inputWarning">Username</label>
						<div class="col-sm-10">
							<form:input type="text" path="username"
								placeholder="Enter Username" required="required"
								class="form-control" />
						</div>
					</div>

					<div class="mb-3 row">
						<label class="col-sm-2 control-label" for="inputWarning">Password</label>
						<div class="col-sm-10">
							<form:input type="password" path="password"
								class="form-control password" placeholder="Enter password"
								required="required" />
						</div>
					</div>
					<div class="mb-3 row">
						<form:button class="btn btn-primary btn-customized mt-3">Login</form:button>
					</div>
				</form:form>
			</div>
		</div>
	</div>
</body>
</html>