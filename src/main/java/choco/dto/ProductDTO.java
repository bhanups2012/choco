package choco.dto;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "product_slab")
public class ProductDTO implements Serializable{

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = javax.persistence.GenerationType.IDENTITY )
	private long id;

	@Column(name = "name")
	private String name;

	@Column(name = "display_name")
	private String displayName;

	@Column(name = "is_cartoon")
	private boolean isCaret;

	@Column(name = "is_kg")
	private boolean isKg;

	@Column(name = "is_jar")
	private boolean isJar;

	@Column(name = "is_Box")
	private boolean isBox;

	@Column(name = "is_bucket")
	private boolean isBucket;

	@Column(name = "is_active")
	private boolean isActive;

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDisplayName() {
		return displayName;
	}

	public void setDisplayName(String displayName) {
		this.displayName = displayName;
	}

	public boolean isCaret() {
		return isCaret;
	}

	public void setCaret(boolean isCaret) {
		this.isCaret = isCaret;
	}

	public boolean isKg() {
		return isKg;
	}

	public void setKg(boolean isKg) {
		this.isKg = isKg;
	}

	public boolean isJar() {
		return isJar;
	}

	public void setJar(boolean isJar) {
		this.isJar = isJar;
	}

	public boolean isBox() {
		return isBox;
	}

	public void setBox(boolean isBox) {
		this.isBox = isBox;
	}

	public boolean isBucket() {
		return isBucket;
	}

	public void setBucket(boolean isBucket) {
		this.isBucket = isBucket;
	}

	public boolean isActive() {
		return isActive;
	}

	public void setActive(boolean isActive) {
		this.isActive = isActive;
	}		
}