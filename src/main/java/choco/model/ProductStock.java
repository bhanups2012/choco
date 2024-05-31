/**
 * 
 */
package choco.model;

import java.util.List;
import java.util.Map;

/**
 * @author bkhushwaha
 *
 */

public class ProductStock {

	private List<Product> products = null;
	private Map<Long, List<SubProduct>> subProducts = null;

	private int productId;

	private int stockId;
	private String product = null;
	private String subProduct = null;
	private String packageType = null;
	private String perPackageWeight = null;
	private String totalPackageCount;
	private String date;
	private String updateDate;
	private String message = null;
	private User user = null;
	private String addDispatchStock = null;
	private Inventory inventory = null;
	private String note = null;
	private String isActive = null;

	public String getIsActive() {
		return isActive;
	}

	public void setIsActive(String isActive) {
		this.isActive = isActive;
	}

	public int getStockId() {
		return stockId;
	}

	public void setStockId(int stockId) {
		this.stockId = stockId;
	}

	public String getNote() {
		return note;
	}

	public void setNote(String note) {
		this.note = note;
	}

	public Inventory getInventory() {
		return inventory;
	}

	public void setInventory(Inventory inventory) {
		this.inventory = inventory;
	}

	public String getAddDispatchStock() {
		return addDispatchStock;
	}

	public void setAddDispatchStock(String addDispatchStock) {
		this.addDispatchStock = addDispatchStock;
	}

	public List<Product> getProducts() {
		return products;
	}

	public void setProducts(List<Product> products) {
		this.products = products;
	}

	public Map<Long, List<SubProduct>> getSubProducts() {
		return subProducts;
	}

	public void setSubProducts(Map<Long, List<SubProduct>> subProducts) {
		this.subProducts = subProducts;
	}

	public String getProduct() {
		return product;
	}

	public void setProduct(String product) {
		this.product = product;
	}

	public String getSubProduct() {
		return subProduct;
	}

	public void setSubProduct(String subProduct) {
		this.subProduct = subProduct;
	}

	public String getPackageType() {
		return packageType;
	}

	public void setPackageType(String packageType) {
		this.packageType = packageType;
	}

	public String getPerPackageWeight() {
		return perPackageWeight;
	}

	public void setPerPackageWeight(String perPackageWeight) {
		this.perPackageWeight = perPackageWeight;
	}

	public String getTotalPackageCount() {
		return totalPackageCount;
	}

	public void setTotalPackageCount(String totalPackageCount) {
		this.totalPackageCount = totalPackageCount;
	}

	public String getDate() {
		return date;
	}

	public void setDate(String date) {
		this.date = date;
	}

	public int getProductId() {
		return productId;
	}

	public void setProductId(int productId) {
		this.productId = productId;
	}

	public String getUpdateDate() {
		return updateDate;
	}

	public void setUpdateDate(String updateDate) {
		this.updateDate = updateDate;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}
}
