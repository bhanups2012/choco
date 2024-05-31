/**
 * 
 */
package choco.model;

import java.util.List;

/**
 * 
 */
public class AddOrDispatchList {

	private List<ProductStock> productStockList;
	private String product = null;
	public String getProduct() {
		return product;
	}

	public void setProduct(String product) {
		this.product = product;
	}

	private List<Product> products ;

	public List<Product> getProducts() {
		return products;
	}

	public void setProducts(List<Product> products) {
		this.products = products;
	}

	private String date = "";

	private String errorMsg = "";

	public String getErrorMsg() {
		return errorMsg;
	}

	public void setErrorMsg(String errorMsg) {
		this.errorMsg = errorMsg;
	}

	public List<ProductStock> getProductStockList() {
		return productStockList;
	}

	public void setProductStockList(List<ProductStock> productStockList) {
		this.productStockList = productStockList;
	}

	public String getDate() {
		return date;
	}

	public void setDate(String date) {
		this.date = date;
	}

}
