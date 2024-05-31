<html>
<head>
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css"
	rel="stylesheet">
<link rel="stylesheet"
	href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.5.0/font/bootstrap-icons.css">
<script
	src="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/js/bootstrap.bundle.min.js"></script>

<style type="text/css">
.navbar>.container, .navbar>.container-fluid, .navbar>.container-lg,
	.navbar>.container-md, .navbar>.container-sm, .navbar>.container-xl,
	.navbar>.container-xxl {
	background: cornflowerblue !important;
}
</style>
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
	<div class="container" style="padding-top: 10px; padding-bottom: 10px;">
		<div class="alert alert-danger alert-dismissible fade show">
			<button type="button" class="btn-close" data-bs-dismiss="alert"></button>
			<strong>Session Expired Please <a class="active" href="/">login</a>
				again!!
			</strong>
		</div>
	</div>



</body>
</html>
