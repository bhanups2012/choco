package choco.dto;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "inventory_copy")
public class InventoryDTO implements Serializable {
	private static final long serialVersionUID = 1L;
	@Id
	@GeneratedValue(strategy = javax.persistence.GenerationType.IDENTITY )
	private long id;
	@Column(name = "product_id")
	private int productId;
	@Column(name = "sub_product_id")
	private int subProductId;
	@Column(name = "total_weight")
	private String totalWeight;
	@Column(name = "name")
	private String name;
	@Column(name = "is_active")
	private int isActive;
	@Column(name = "carat33")
	private String carat33;
	@Column(name = "carat25")
	private String carat25;
	@Column(name = "carat20")
	private String carat20;
	@Column(name = "box10")
	private String box10;
	@Column(name = "box12")
	private String box12;
	@Column(name = "box13")
	private String box13;
	@Column(name = "box14")
	private String box14;
	@Column(name = "box15")
	private String box15;
	@Column(name = "box18")
	private String box18;
	@Column(name = "box20")
	private String box20;
	@Column(name = "box25")
	private String box25;
	@Column(name = "box30")
	private String box30;
	@Column(name = "box50")
	private String box50;
	@Column(name = "bucket5")
	private String bucket5;
	@Column(name = "bucket20")
	private String bucket20;
	@Column(name = "bucket25")
	private String bucket25;
	@Column(name = "bucket40")
	private String bucket40;
	@Column(name = "bucket50")
	private String bucket50;

	public long getId() {
		return this.id;
	}

	public void setId(final long id) {
		this.id = id;
	}

	public int getProductId() {
		return this.productId;
	}

	public void setProductId(final int productId) {
		this.productId = productId;
	}

	public int getSubProductId() {
		return this.subProductId;
	}

	public void setSubProductId(final int subProductId) {
		this.subProductId = subProductId;
	}

	public String getTotalWeight() {
		return this.totalWeight;
	}

	public void setTotalWeight(final String totalWeight) {
		this.totalWeight = totalWeight;
	}

	public String getName() {
		return this.name;
	}

	public void setName(final String name) {
		this.name = name;
	}

	public int getIsActive() {
		return this.isActive;
	}

	public void setIsActive(final int isActive) {
		this.isActive = isActive;
	}

	public String getCarat33() {
		return this.carat33;
	}

	public void setCarat33(final String carat33) {
		this.carat33 = carat33;
	}

	public String getCarat25() {
		return this.carat25;
	}

	public void setCarat25(final String carat25) {
		this.carat25 = carat25;
	}

	public String getCarat20() {
		return this.carat20;
	}

	public void setCarat20(final String carat20) {
		this.carat20 = carat20;
	}

	public String getBox10() {
		return this.box10;
	}

	public void setBox10(final String box10) {
		this.box10 = box10;
	}

	public String getBox12() {
		return this.box12;
	}

	public void setBox12(final String box12) {
		this.box12 = box12;
	}

	public String getBox13() {
		return this.box13;
	}

	public void setBox13(final String box13) {
		this.box13 = box13;
	}

	public String getBox15() {
		return this.box15;
	}

	public void setBox15(final String box15) {
		this.box15 = box15;
	}

	public String getBox18() {
		return this.box18;
	}

	public void setBox18(final String box18) {
		this.box18 = box18;
	}

	public String getBox20() {
		return this.box20;
	}

	public void setBox20(final String box20) {
		this.box20 = box20;
	}

	public String getBox25() {
		return this.box25;
	}

	public void setBox25(final String box25) {
		this.box25 = box25;
	}

	public String getBox30() {
		return this.box30;
	}

	public void setBox30(final String box30) {
		this.box30 = box30;
	}

	public String getBox50() {
		return this.box50;
	}

	public void setBox50(final String box50) {
		this.box50 = box50;
	}

	public String getBucket5() {
		return this.bucket5;
	}

	public void setBucket5(final String bucket5) {
		this.bucket5 = bucket5;
	}

	public String getBucket20() {
		return this.bucket20;
	}

	public void setBucket20(final String bucket20) {
		this.bucket20 = bucket20;
	}

	public String getBucket25() {
		return this.bucket25;
	}

	public void setBucket25(final String bucket25) {
		this.bucket25 = bucket25;
	}

	public String getBucket40() {
		return bucket40;
	}

	public void setBucket40(String bucket40) {
		this.bucket40 = bucket40;
	}

	public String getBucket50() {
		return bucket50;
	}

	public void setBucket50(String bucket50) {
		this.bucket50 = bucket50;
	}
	public String getBox14() {
		return box14;
	}

	public void setBox14(String box14) {
		this.box14 = box14;
	}

}