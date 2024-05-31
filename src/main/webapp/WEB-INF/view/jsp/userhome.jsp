<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ page import="choco.model.Session"%>
<!DOCTYPE html>
<html lang="en">
<head>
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
		<nav class="navbar navbar-expand-lg navbar-light bg-light">
			<div class="container-fluid">
				<a href="userhome" class="navbar-brand">ChocoTown</a>
				<button type="button" class="navbar-toggler"
					data-bs-toggle="collapse" data-bs-target="#navbarCollapse">
					<span class="navbar-toggler-icon"></span>
				</button>
				<div class="collapse navbar-collapse justify-content-between"
					id="navbarCollapse">
					<div class="navbar-nav">
						<c:if test="${session.role.equals('a,as,ds') || session.role.equals('sa,a,as,ds')}">
						<a href="inventory" class="nav-item nav-link active">Inventory</a>
						</c:if>
						<c:if test="${session.role.equals('as') || session.role.equals('sa,a,as,ds') || session.role.equals('a,as,ds')}">
						<div class="nav-item dropdown">
							<a href="#" class="nav-link dropdown-toggle"
								data-bs-toggle="dropdown">Add Stock</a>
							<div class="dropdown-menu">
							<c:if test="${session.role.equals('as') || session.role.equals('sa,a,as,ds') || session.role.equals('a,as,ds')}">
								<a href="addStock" class="dropdown-item">Add</a>
								</c:if>
								<c:if test="${session.role.equals('a,as,ds') || session.role.equals('sa,a,as,ds')}">
								<a href="addStockList" class="dropdown-item">List</a>
								</c:if>
							</div>
						</div>
						</c:if>
						<c:if test="${session.role.equals('ds') || session.role.equals('sa,a,as,ds') || session.role.equals('a,as,ds')}">
						<div class="nav-item dropdown">
						<c:if test="${session.role.equals('ds') || session.role.equals('sa,a,as,ds') || session.role.equals('a,as,ds')}">
							<a href="#" class="nav-link dropdown-toggle" data-bs-toggle="dropdown">Dispatch Stock</a>
							</c:if>
							<div class="dropdown-menu">
							
							<c:if test="${session.role.equals('ds') || session.role.equals('sa,a,as,ds') || session.role.equals('a,as,ds')}">
								<a href="dispatchStock" class="dropdown-item">Dispatch</a>
							</c:if>
							<c:if test="${session.role.equals('a,as,ds') || session.role.equals('sa,a,as,ds')}">
								 <a href="dispatchStockList" class="dropdown-item">List</a>
							</c:if>
							</div>
						</div>
						</c:if>
						<c:if test="${session.role.equals('sa,a,as,ds')}">
						<div class="nav-item dropdown">
							<a href="#" class="nav-link dropdown-toggle"
								data-bs-toggle="dropdown">User</a>
							<div class="dropdown-menu">
								<a href="addUser" class="dropdown-item">Add</a> <a
									href="userList" class="dropdown-item">List</a>
							</div>
						</div>
						</c:if>
					</div>
					<!--  <form class="d-flex">
                    <div class="input-group">
                        <input type="date" class="form-control" placeholder="Search">
                        <button type="button" class="btn btn-secondary"><i class="bi-search"></i></button>
                    </div>
                </form> -->
					<div class="navbar-nav">
						<a href="logout" class="nav-item nav-link">Logout</a>
					</div>
				</div>
			</div>
		</nav>
	</div>
</body>
</html>