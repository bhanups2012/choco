package choco.dto;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "add_dispatch_stock")
public class ProductStockDTO implements Serializable {
	private static final long serialVersionUID = 1L;
	@Id
	@GeneratedValue(strategy = javax.persistence.GenerationType.IDENTITY)
	private long id;
	@Column(name = "user_id")
	private int userId;
	@Column(name = "product_id")
	private int productId;
	@Column(name = "sub_product_id")
	private int subProductId;
	@Column(name = "per_packing_weight")
	private String perPackingWeight;
	@Column(name = "packing_type")
	private String packingType;
	@Column(name = "unit")
	private int unit;
	@Column(name = "date")
	private String date;
	@Column(name = "updated_date")
	private String updatedDate;
	@Column(name = "add_or_dispatch")
	private int addOrDispatch;
	@Column(name = "create_date")
	private String createDate;
	@Column(name = "is_active")
	private int isActive;
	@Column(name = "note")
	private String note;

	@Column(name = "dispatch_delete_notes")
	private String dispatchDeleteNotes;

	public String getDispatchDeleteNotes() {
		return dispatchDeleteNotes;
	}

	public void setDispatchDeleteNotes(String dispatchDeleteNotes) {
		this.dispatchDeleteNotes = dispatchDeleteNotes;
	}

	public String getCreateDate() {
		return this.createDate;
	}

	public String getNote() {
		return this.note;
	}

	public void setNote(final String note) {
		this.note = note;
	}

	public void setCreateDate(final String createDate) {
		this.createDate = createDate;
	}

	public int getIsActive() {
		return this.isActive;
	}

	public void setIsActive(final int isActive) {
		this.isActive = isActive;
	}

	public long getId() {
		return this.id;
	}

	public void setId(final long id) {
		this.id = id;
	}

	public int getUserId() {
		return this.userId;
	}

	public void setUserId(final int userId) {
		this.userId = userId;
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

	public String getPerPackingWeight() {
		return this.perPackingWeight;
	}

	public void setPerPackingWeight(final String perPackingWeight) {
		this.perPackingWeight = perPackingWeight;
	}

	public String getPackingType() {
		return this.packingType;
	}

	public void setPackingType(final String packingType) {
		this.packingType = packingType;
	}

	public int getUnit() {
		return this.unit;
	}

	public void setUnit(final int unit) {
		this.unit = unit;
	}

	public String getDate() {
		return this.date;
	}

	public void setDate(final String date) {
		this.date = date;
	}

	public String getUpdatedDate() {
		return this.updatedDate;
	}

	public void setUpdatedDate(final String updatedDate) {
		this.updatedDate = updatedDate;
	}

	public int getAddOrDispatch() {
		return this.addOrDispatch;
	}

	public void setAddOrDispatch(final int addOrDispatch) {
		this.addOrDispatch = addOrDispatch;
	}
}
