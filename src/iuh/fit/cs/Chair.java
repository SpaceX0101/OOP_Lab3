/**
 * @description: Chair
 * @author: Bui Nguyen Thanh Phi
 * @version: 1.0
 * @created: Sep 5, 2025 9:43:31 AM
 */

package iuh.fit.cs;

public class Chair extends Facilities {
	private boolean withBackrest;

	public Chair(String id, Material material, Size size, int numLegs, boolean withBackrest) {
		super(id, material, size, numLegs);
		this.withBackrest = withBackrest;
	}

	@Override 
	public double Weight() {
		double nangNangCuaGhe = this.withBackrest ? 20.0 : 0.0;
		return (double) this.numLegs * 10 + nangNangCuaGhe;
	}
	
	public boolean isWithBackrest() {
		return withBackrest;
	}

	public void setWithBackrest(boolean withBackrest) {
		this.withBackrest = withBackrest;
	}
	
	
}

