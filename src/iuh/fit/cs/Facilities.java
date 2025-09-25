/**
 * @description: Facibility
 * @author: Bui Nguyen Thanh Phi
 * @version: 1.0
 * @created: Sep 4, 2025 8:47:59 PM
 */

package iuh.fit.cs;

public abstract class Facilities {
	protected String id;
	protected Material material;
	protected Size size;
	protected int numLegs;
	
	
	public Facilities(String id, Material material, Size size, int numLegs) {
		setId(id);
		setMaterial(material);
		setSize(size);
		setNumLegs(numLegs);
	}
	
	public abstract double Weight();

	public String getId() {
		return id;
	}

	public void setId(String id) {
		if(id == null || id.trim().isEmpty()) {
			throw new IllegalArgumentException("ID not null");
		}
		this.id = id;
	}

	public Material getMaterial() {
		return material;
	}

	public void setMaterial(Material material) {
		if(material == null) {
			throw new IllegalArgumentException("Material not null");
		}
		this.material = material;
	}

	public Size getSize() {
		return size;
	}

	public void setSize(Size size) {
		if(size == null) {
			throw new IllegalArgumentException("Size not null");
		}
		this.size = size;
	}

	public int getNumLegs() {
		return numLegs;
	}

	public void setNumLegs(int numLegs) {
		if(numLegs <= 0) {
			throw new IllegalArgumentException("Number of legs > 0");
		}
		this.numLegs = numLegs;
	}
	
	
	
	
	
}	