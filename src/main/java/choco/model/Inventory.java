/**
 * 
 */
package choco.model;

/**
 * 
 */
public class Inventory {

	private int product;
	private int subProduct;
	private String totalWeight = null;
	private String lastUpdate = null;
	private int isActive;
	private String name = null;
	private String caratWeight = "-";
	private String boxWeight = "-";
	private String bucketWeight = "-";
	
	public String getTotalBox() {
		return totalBox;
	}

	public void setTotalBox(String totalBox) {
		this.totalBox = totalBox;
	}

	private String totalBox=null;

	public String getCaratWeight() {
		return caratWeight;
	}

	public void setCaratWeight(String caratWeight) {
		this.caratWeight = caratWeight;
	}

	public String getBoxWeight() {
		return boxWeight;
	}

	public void setBoxWeight(String boxWeight) {
		this.boxWeight = boxWeight;
	}

	public String getBucketWeight() {
		return bucketWeight;
	}

	public void setBucketWeight(String bucketWeight) {
		this.bucketWeight = bucketWeight;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getProduct() {
		return product;
	}

	public void setProduct(int product) {
		this.product = product;
	}

	public int getSubProduct() {
		return subProduct;
	}

	public void setSubProduct(int subProduct) {
		this.subProduct = subProduct;
	}

	public String getTotalWeight() {
		return totalWeight;
	}

	public void setTotalWeight(String totalWeight) {
		this.totalWeight = totalWeight;
	}

	public String getLastUpdate() {
		return lastUpdate;
	}

	public void setLastUpdate(String lastUpdate) {
		this.lastUpdate = lastUpdate;
	}

	public int getIsActive() {
		return isActive;
	}

	public void setIsActive(int isActive) {
		this.isActive = isActive;
	}

}
