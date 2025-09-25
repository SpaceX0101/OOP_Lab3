/**
 * @description: TODO
 * @author: Bui Nguyen Thanh Phi
 * @version: 1.0
 * @created: Sep 4, 2025 8:28:54 PM
 */

package iuh.fit.cs;

public enum FurColor {
	SOLID("Solid"),
	PATTERN("Pattern");

	private final String meaning;

	/**
	 * @param meaning
	 */
	private FurColor(String meaning){
		this.meaning = meaning;
	}

	@Override
	public String toString(){
		return this.meaning;
	}
}

