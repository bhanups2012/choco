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
			<h5>Delete Stock Entry</h5>
			<strong>Added stock allowed with in 1hr to delete!!</strong>

		</div>
		<!-- <div class="spinner-border m-5" role="status">
 			 <span class="visually-hidden">Loading...</span>
		 </div> -->
		<form:form action="deleteAddedStockList"
			modelAttribute="deleteAddedStockList" method="get" id="testMy">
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

		<display:table style="border: 2px solid #cccccc; "
			name="${deleteAddedStockList.productStockList}" pagesize="10"
			uid="deleteAddedStock" requestURI="deleteAddedStockList"
			class="table table-striped" export="false" >

			<display:column property="date" title="Stock Entry Date" />

			<display:column property="product" title="Product" />

			<display:column property="subProduct" title="Sub Product" />

			<display:column property="packageType" title="Package Type" />

			<display:column property="perPackageWeight"
				title="Per Package Weight" />

			<display:column property="totalPackageCount"
				title="Total Package Count" />

			<display:column property="note" title="Note" />

			<display:column title="Delete " media="html">
				<c:if test="${deleteAddedStock.message.equals('da')}">
					<c:if test="${deleteAddedStock.isActive.equals('0')}">
						<b>Deleted</b>
					</c:if>
					<c:if test="${deleteAddedStock.isActive.equals('1')}">
						<a href="deleteAddedStock?stockId=${deleteAddedStock.stockId}"
							onclick="callApi(${deleteAddedStock.stockId},event)">Delete</a>
					</c:if>
				</c:if>
				<c:if test="${deleteAddedStock.message.equals('na')}">
					<b>Delete option timeout</b>
				</c:if>
			</display:column>
		</display:table>
	</div>
</body>
<script>
function callApi(stockId, event){
	var answer = confirm('Are you sure that you want to delete ?');
	  if (!answer) {
		  event.preventDefault();
	  }else{
		  var x = document.getElementById("deleteAddedStock");
		  if (x.style.display === "none") {
		    x.style.display = "block";
		  } else {
		    x.style.display = "none";
		  }
		 show(document.getElementById('deleteRecordTable'));
		 event.submit(event);
	  }
		 
}
</script>
</html>