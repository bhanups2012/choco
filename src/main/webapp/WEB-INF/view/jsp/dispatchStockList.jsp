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
	<div class="container" style="padding-top: 10px; padding-bottom: 10px;">
		<div class="alert alert-warning" role="alert">
			<h4>Day Wise Stock Dispatch Entry Report</h4>
		</div>
		<form:form action="dispatchStockList"
			modelAttribute="addOrDispatchList" method="get">
			<table class="table table-striped">
				<tr>
					<td align="center">
						<div class="mb-10 row">
							<label for="text" class="col-sm-2 col-form-label">Select
								Date</label>
							<div class="col-sm-5">
								<form:input type="date" path="date"
									class="form-control-plaintext" />
							</div>
						</div>
					</td>
					
					<td align="center">
						<div class="form-group has-success has-feedback">
							<div class="mb-10 row">
								<div class="col-sm-5">
									<form:select path="product" class="form-control"
										multiple="none" >
										<form:option value="0" label="Select Main Product" />
										<c:forEach items="${addOrDispatchList.products}" var="version">
											<form:option value="${version.id}"
												label="${version.displayName}" />
										</c:forEach>
									</form:select>
								</div>
							</div>
						</div>
					</td>

					<td>
						<div class="mb-10 row">
							<div class="col-sm-10">
								<button class="btn btn-primary" type="submit"
									data-mdb-ripple-color="dark">Search Record</button>
							</div>
						</div>
					</td>
				</tr>
			</table>
		</form:form>
		<display:table style="width:100%; border: 2px solid #cccccc; "
			name="${addOrDispatchList.productStockList}" pagesize="10"
			uid="addOrDispatchList.productStockList"
			requestURI="dispatchStockList" class="table table-striped"
			export="false">

			<display:column property="date" title="Stock Dispatch Date" />

			<display:column property="product" title="Product" />

			<display:column property="subProduct" title="Sub Product" />

			<display:column property="packageType" title="Package Type" />

			<display:column property="perPackageWeight"
				title="Per Package Weight" />

			<display:column property="totalPackageCount"
				title="Total Package Count" />

			<display:column property="note" title="Note" />

		</display:table>
	</div>
</body>
</html>