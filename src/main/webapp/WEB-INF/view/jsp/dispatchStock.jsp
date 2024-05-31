<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<script
	src="https://ajax.googleapis.com/ajax/libs/jquery/3.3.1/jquery.min.js"></script>
<meta charset="utf-8">
<style type="text/css">
#weight {
	width: 200px;
}

#productStock {
	border: none;
}

#stock_disc {
	animation: hideAnimation 0s ease-in 2s;
	animation-fill-mode: forwards;
}

#stock_disc_error {
	animation: hideAnimation 0s ease-in 2s;
	animation-fill-mode: forwards;
}

#stock_disc_error2 {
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
	align: center;
	font-size: 24px
}

.testColor1 {
	color: green;
	font-size: 24px
}
</style>
<script type="text/javascript">
	function subProdlist() {
		var prodId = document.getElementById("prod").value;
		$.ajax({
			type : "GET",
			url : 'getSubProd?prodId=' + prodId,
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
		var prodId = document.getElementById("prod").value;
		while (item.hasChildNodes()) {
			item.removeChild(item.lastChild);
		}

		for (var i = 0; i < data.length; i++) {
			var ids = data[i].id;
			var name = data[i].displayName;
			var option1 = document.createElement('option');
			option1.text = name;
			option1.id = ids;
			option1.value = ids;

			item.appendChild(option1);
		}

		var weights = [ "" ];

		switch (prodId) {

		case "1":
			document.getElementsByName('packageType')[2].disabled = true;
			document.getElementsByName('packageType')[0].disabled = true;
			document.getElementsByName('packageType')[1].disabled = false;
			document.getElementById("box").checked = true;
			const weights11 = [ "15kg", "25kg" ];
			forBox(weights11)
			break;
		case "2":
			document.getElementsByName('packageType')[2].disabled = true;
			document.getElementsByName('packageType')[0].disabled = true;
			document.getElementsByName('packageType')[1].disabled = false;
			document.getElementById("box").checked = true;
			const weights12 = [ "15kg", "25kg" ];
			forBox(weights12)
			break;

		case "3":
			document.getElementsByName('packageType')[2].disabled = true;
			document.getElementsByName('packageType')[0].disabled = true;
			document.getElementsByName('packageType')[1].disabled = false;
			document.getElementById("box").checked = true;
			const weights21 = [ "15kg", "25kg" ];
			forBox(weights21)
			break;

		case "4":
			document.getElementsByName('packageType')[2].disabled = true;
			document.getElementsByName('packageType')[1].disabled = false;
			document.getElementsByName('packageType')[0].disabled = true;
			document.getElementById("box").checked = true;
			const weights22 = [ "15kg", "25kg" ];
			forBox(weights22)
			break;

		case "5":
			document.getElementsByName('packageType')[1].disabled = false;
			document.getElementsByName('packageType')[2].disabled = true;
			document.getElementsByName('packageType')[0].disabled = true;
			document.getElementById("box").checked = true;
			const weights23 = [ "15kg", "20kg", "25kg" ];
			forBox(weights23)
			break;

		case "6":
			document.getElementsByName('packageType')[0].disabled = true;
			document.getElementsByName('packageType')[2].disabled = false;
			document.getElementsByName('packageType')[1].disabled = false;
			document.getElementById("box").checked = true;
			const weights2 = [ "12kg", "15kg", "20kg" ];
			forBox(weights2)
			break;

		case "7":
			document.getElementsByName('packageType')[0].disabled = true;
			document.getElementsByName('packageType')[2].disabled = false;
			document.getElementsByName('packageType')[1].disabled = false;
			document.getElementById("box").checked = true;
			const weights3 = [ "12kg" ];
			forBox(weights3)
			break;

		case "8":
			document.getElementsByName('packageType')[0].disabled = true;
			document.getElementsByName('packageType')[1].disabled = false;
			document.getElementsByName('packageType')[2].disabled = true;
			document.getElementById("box").checked = true;
			const weights4 = [ "10kg", "15kg", "25kg" ];
			forBox(weights4)
			break;

		case "9":
			document.getElementsByName('packageType')[0].disabled = true;
			document.getElementsByName('packageType')[1].disabled = false;
			document.getElementsByName('packageType')[2].disabled = true;
			document.getElementById("box").checked = true;
			const weights5 = [ "10kg", "15kg", "25kg" ];
			forBox(weights5)
			break;

		case "10":
			document.getElementsByName('packageType')[0].disabled = false;
			document.getElementsByName('packageType')[1].disabled = true;
			document.getElementsByName('packageType')[2].disabled = true;
			document.getElementById("carat").checked = true;
			const weights6 = [ "20kg", "25kg" ];
			forCaret(weights6)
			break;

		case "11":
			document.getElementsByName('packageType')[0].disabled = true;
			document.getElementsByName('packageType')[1].disabled = false;
			document.getElementsByName('packageType')[2].disabled = true;
			document.getElementById("box").checked = true;
			const weights7 = [ "18kg", "50kg" ];
			forBox(weights7)
			break;

		case "12":
			document.getElementsByName('packageType')[0].disabled = true;
			document.getElementsByName('packageType')[1].disabled = false;
			document.getElementsByName('packageType')[2].disabled = true;
			document.getElementById("box").checked = true;
			const weights8 = [ "30kg" ];
			forBox(weights8)
			break;
		case "13":
			document.getElementsByName('packageType')[0].disabled = false;
			document.getElementsByName('packageType')[1].disabled = false;
			document.getElementsByName('packageType')[2].disabled = true;
			document.getElementById("carat").checked = true;
			const weights13 = [ "20kg" ];
			forCaret(weights13)
			break;
		case "14":
			document.getElementsByName('packageType')[0].disabled = false;
			document.getElementsByName('packageType')[1].disabled = false;
			document.getElementsByName('packageType')[2].disabled = true;
			document.getElementById("carat").checked = true;
			const weights14 = [ "20kg" ];
			forCaret(weights14)
			break;
		case "15":
			document.getElementsByName('packageType')[0].disabled = true;
			document.getElementsByName('packageType')[1].disabled = false;
			document.getElementsByName('packageType')[2].disabled = true;
			document.getElementById("box").checked = true;
			const weights9 = [ "10kg" ];
			forCaret(weights9)
			break;
		case "16":
			document.getElementsByName('packageType')[0].disabled = true;
			document.getElementsByName('packageType')[1].disabled = false;
			document.getElementsByName('packageType')[2].disabled = false;
			document.getElementById("box").checked = true;
			const weights10 = [ "20kg" ];
			forCaret(weights10)
			break;
		}
	}

	function forCaret(weights) {
		var prodId = document.getElementById("prod").value;
		if (weights === undefined) {
			if (prodId === "13" || prodId === "14") {
				weights = [ "20kg" ];
			}
		}

		var weight = document.getElementById('weightId');
		while (weight.hasChildNodes()) {
			weight.removeChild(weight.lastChild);
		}

		for (var i = 0; i < weights.length; i++) {
			var weightOption1 = document.createElement('option');
			weightOption1.text = weights[i];
			weightOption1.id = weights[i];
			weightOption1.value = weights[i];
			weight.appendChild(weightOption1);
		}
	}

	function forBox(weights) {

		var prodId = document.getElementById("prod").value;
		if (weights === undefined) {
			if (prodId === "1" || prodId === "2" || prodId === "3"
					|| prodId === "4" || prodId === "5") {
				weights = [ "15kg", "25kg" ];
			} else if (prodId === "6") {
				weights = [ "12kg","15kg", "20kg" ];
			} else if (prodId === "7") {
				weights = [ "12kg" ];
			} else if (prodId === "13" || prodId === "14") {
				weights = [ "13kg" ];
			} else if (prodId === "16") {
				weights = [ "20kg" ];
			}
		}

		var weight = document.getElementById('weightId');
		while (weight.hasChildNodes()) {
			weight.removeChild(weight.lastChild);
		}

		for (var i = 0; i < weights.length; i++) {
			var weightOption1 = document.createElement('option');
			weightOption1.text = weights[i];
			weightOption1.id = weights[i];
			weightOption1.value = weights[i];
			weight.appendChild(weightOption1);
		}
	}

	function forBucket(weights) {
		var prodId = document.getElementById("prod").value;
		if (weights === undefined) {
			if (prodId === "6" || prodId === "7") {
				weights = [ "5kg", "20kg", "25kg" ];
			}else if(prodId === "16"){
				weights = [ "40kg" , "50kg" ];
			}
		}

		var weight = document.getElementById('weightId');
		while (weight.hasChildNodes()) {
			weight.removeChild(weight.lastChild);
		}

		for (var i = 0; i < weights.length; i++) {
			var weightOption1 = document.createElement('option');
			weightOption1.text = weights[i];
			weightOption1.id = weights[i];
			weightOption1.value = weights[i];
			weight.appendChild(weightOption1);
		}
	}
</script>
<body>
	<jsp:include page="userheader.jsp"></jsp:include>

	<div class="container" style="padding-top: 10px; padding-bottom: 10px;">
		<div class="alert alert-warning" role="alert">
			<h4>Dispatch Stock Entry</h4>
		</div>


		<c:if test="${productStock.message.equals('success')}">
			<div class="alert alert-success alert-dismissible fade show">
				<button type="button" class="btn-close" data-bs-dismiss="alert"></button>
				<strong>Success! Stock Dispatched</strong>
			</div>
		</c:if>
		<c:if test="${productStock.message.equals('fail')}">
			<div class="alert alert-danger alert-dismissible fade show">
				<button type="button" class="btn-close" data-bs-dismiss="alert"></button>
				<strong>There is issue while Dispatched Added. Please
					contact to support!!</strong>
			</div>

		</c:if>
		<c:if test="${productStock.message.equals('fail_pux')}">
			<div class="alert alert-danger alert-dismissible fade show">
				<button type="button" class="btn-close" data-bs-dismiss="alert"></button>
				<strong>Unable to dispatch! We're out of stock!!</strong>
			</div>

		</c:if>


		<form:form action="dispatchStock" modelAttribute="productStock"
			class="form-horizontal" method="post">

			<div class="mb-3 row">
				<label for="text" class="col-sm-2 col-form-label">Stock
					Dispatch Date</label>
				<div class="col-sm-2">
					<form:input type="date" path="date" class="form-control" />
				</div>
			</div>
			<div class="mb-3 row">
				<label for="text" class="col-sm-2 col-form-label">Main
					Product</label>
				<div class="col-sm-4">
					<form:select path="product" class="form-control" multiple="none"
						id="prod" onchange="subProdlist()" required="required">
						<form:option value="0" label="Select Product" />
						<c:forEach items="${productStock.products}" var="version">
							<form:option value="${version.id}" label="${version.displayName}" />
						</c:forEach>
					</form:select>
				</div>
			</div>

			<div class="mb-3 row">
				<label for="text" class="col-sm-2 col-form-label">Sub
					Product</label>
				<div class="col-sm-2">
					<form:select path="subProduct" class="form-control" multiple="none"
						id="subProd" required="required">
					</form:select>
				</div>
			</div>
			<div class="mb-3 row">
				<label for="text" class="col-sm-2 col-form-label">Package
					Type</label>
				<div class="col-sm-4">
					<label class="form-check-label" for="radio1"
						style="padding-right: 15px"> <form:radiobutton
							path="packageType" value="CARAT" required="required" id="carat"
							onchange="forCaret()" />CARAT
					</label>
					<%-- <label class="form-check-label" for="radio1" style="padding-right: 15px">
        		 		<form:radiobutton path="packageType" value="JAR" required="required" />JAR
        		 </label> --%>
					<label class="form-check-label" for="radio1"
						style="padding-right: 15px"> <form:radiobutton
							path="packageType" value="BOX" required="required" id="box"
							onchange="forBox()" />BOX
					</label> <label class="form-check-label" for="radio1"
						style="padding-right: 15px"> <form:radiobutton
							path="packageType" value="BUCKET" required="required" id="bucket"
							onchange="forBucket()" />BUCKET
					</label>
				</div>
			</div>
			<div class="mb-3 row">
				<label for="text" class="col-sm-2 col-form-label">Per
					Package Weight</label>
				<div class="col-sm-4">
					<form:select path="perPackageWeight" class="form-control"
						multiple="none" id="weightId" required="required"
						placeholder="Total Weight">
					</form:select>
				</div>
				<%-- <form:input type="number" path="perPackageWeight"  class="form-control" id="weight"  step="any"/>KG --%>
			</div>

			<div class="mb-3 row">
				<label for="text" class="col-sm-2 col-form-label">Total
					Package Count</label>
				<div class="col-sm-4">
					<form:input type="number" path="totalPackageCount"
						placeholder="Total Unit" required="required" class="form-control"
						id="weight" />
				</div>
			</div>

			<div class="mb-3 row">
				<label for="text" class="col-sm-2 col-form-label">Note</label>
				<div class="col-sm-4">
					<form:input type="text" path="note" placeholder="Add stock note"
						class="form-control" />
				</div>
			</div>

			<div class="mb-3 row">
				<form:button class="btn btn-primary mt-1">Dispatch Stock</form:button>
			</div>
		</form:form>
	</div>
</body>
</html>