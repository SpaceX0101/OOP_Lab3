/**
 * @description: Table
 * @author: Bui Nguyen Thanh Phi
 * @version: 1.0
 * @created: Sep 5, 2025 9:31:35 AM
 */

package iuh.fit.cs;

public class Table extends Facilities{
	private double Width;
	private double Length;
	
	public Table(String id, Material material, Size size, int numLegs, double width, double length) {
		super(id, material, size, numLegs);
		if(width <= 0 || length <= 0) {
			throw new IllegalArgumentException("Width and Length > 0");
		}
		this.Width = width;
		this.Length = length;
	}
	
	@Override
	public double Weight() {
		return (double)this.numLegs * 10 + (this.Width * this.Length * 10);
	}

	public double getWidth() {
		return Width;
	}

	public void setWidth(double width) {
		if(Width <= 0) {
			throw new IllegalArgumentException("Width > 0");
		}
		this.Width = width;
	}

	public double getLength() {
		return Length;
	}

	public void setLength(double length) {
		if(Length <= 0) {
			throw new IllegalArgumentException("Length > 0");
		}
		this.Length = length;
	}
	
	
	
}

