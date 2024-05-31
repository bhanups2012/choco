/**
 * 
 */
package choco.model;

/**
 * @author bkhushwaha
 *
 */
public class Product {

	private long id;

	private String name;
	private String displayName;
	private boolean isCaret;
	private boolean isKg;
	private boolean isJar;
	private boolean isBox;
	private boolean isBucket;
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
