/**
 * @description: TODO
 * @author: Bui Nguyen Thanh Phi
 * @version: 1.0
 * @created: Sep 4, 2025 8:28:45 PM
 */

package iuh.fit.cs;

public enum Gender {
	MALE("Male"),
	FEMALE("Female");

	private final String gender;

	/**
	 * @param gender
	 */
	private Gender(String gender){
		this.gender = gender;
	}

	@Override
	public String toString(){
		return this.gender;
	}
}