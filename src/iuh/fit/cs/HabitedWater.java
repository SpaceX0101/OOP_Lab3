/**
 * @description: TODO
 * @author: Bui Nguyen Thanh Phi
 * @version: 1.0
 * @created: Sep 4, 2025 8:29:42 PM
 */

package iuh.fit.cs;

public enum HabitedWater {
	SALTWATER("Saltwater"),
	FRESHWATER("Freshwater"),
	BRACKISHWATER("Brackish water");

	private final String water;

	/**
	 * * @param water
	 */
	private HabitedWater(String water){
		this.water = water;
	}

	@Override
	public String toString(){
		return this.water;
	}
}