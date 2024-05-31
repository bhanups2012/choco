<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="utf-8">
<meta name="viewport" content="width=device-width, initial-scale=1">

<script
	src="https://ajax.googleapis.com/ajax/libs/jquery/3.3.1/jquery.min.js"></script>
<style type="text/css">
#weight {
	width: 200px;
}

.testColor2 {
	color: red;
	align: center;
	font-size: 24px
}

.testColor1 {
	color: green;
	font-size: 24px
}

#stock_added {
	animation: hideAnimation 0s ease-in 5s;
	animation-fill-mode: forwards;
}

@
keyframes hideAnimation {to { visibility:hidden;
	width: 0;
	height: 0;
}
</style>
<script type="text/javascript">
	function subProdlist() {
		var prodId = document.getElementById("prod").value;
		var prodId = $.ajax({
			type : "GET",
			url : 'getProdInventory?prodId=' + prodId,
			success : function(data) {
				pushSubProdList(data);
			},
			error : function(data) {
				alert(data.toString());
			}
		});
	}

	function pushSubProdList(data) {
		var item = document.getElementById('subProd');
		var rows = '';
		while (item.hasChildNodes()) {
			item.removeChild(item.lastChild);
		}
		var header = item.createTHead();
		var hrow = header.insertRow(0);
		var hcell = hrow.insertCell(0);
		hcell.innerHTML = '<b>Product Name<b>';
		var hcell2 = hrow.insertCell(1);
		hcell2.innerHTML = '<b>Total Crate count</b>';
		var hcell3 = hrow.insertCell(2);
		hcell3.innerHTML = '<b>Box count</b>';
		var hcell4 = hrow.insertCell(3);
		hcell4.innerHTML = '<b>Total Bucket count</b>';
		var hcell5 = hrow.insertCell(4);
		hcell5.innerHTML = '<b>Total Weight</b>';
		for (var i = 0; i < data.length; i++) {
			var row = item.insertRow(i + 1);
			var cell1 = row.insertCell(0);
			var cell2 = row.insertCell(1);
			var cell3 = row.insertCell(2);
			var cell4 = row.insertCell(3);
			var cell5 = row.insertCell(4);
			cell1.innerHTML = data[i].name;
			cell2.innerHTML = data[i].caratWeight;
			cell3.innerHTML = data[i].boxWeight;
			cell4.innerHTML = data[i].bucketWeight;
			cell5.innerHTML = data[i].totalWeight;
		}
	}
</script>
<body>
	<jsp:include page="userheader.jsp"></jsp:include>

	<div class="container" style="padding-top: 20px; padding-bottom: 50px;">
		<div class="alert alert-warning" role="alert">
			<h4>Chocotown Inventory</h4>
		</div>

		<span class="testColor1" id="stock_added"></span>

		<form:form action="addStock" modelAttribute="productStock"
			class="form-horizontal" method="post">
			<table class="table table-striped">
				<tr>
					<td align="center">
						<div class="form-group has-success has-feedback">
							<div class="mb-10 row">
								<div class="col-sm-5">
									<form:select path="product" class="form-control"
										multiple="none" id="prod" onchange="subProdlist()">
										<form:option value="0" label="Select Main Product" />
										<c:forEach items="${productStock.products}" var="version">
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
								<button class="btn btn-primary" type="button" onClick="subProdlist()"
									data-mdb-ripple-color="dark">Refresh</button>
							</div>
						</div>

					</td>
				</tr>
			</table>
			<table class="table table-striped" id='subProd'>
				<thead>
					<tr>
						<th>Product Name</th>
						<th>Total Crate count</th>
						<th>Total Box count</th>
						<th>Total Bucket count</th>
						<th>Total Weight</th>
					</tr>
				</thead>
				<tbody>

				</tbody>
			</table>
		</form:form>
	</div>
</body>
</html>
