/**
 * @description: TODO
 * @author: Bui Nguyen Thanh Phi
 * @version: 1.0
 * @created: Sep 4, 2025 8:29:30 PM
 */

package iuh.fit.cs;

public class Cat extends Animal {

	private FurColor furColor;

	public Cat(){
		super();
	}

	/**
	 * @param gender
	 * @param age
	 * @param furColor
	 */
	public Cat(Gender gender, int age, FurColor furColor){
		super(gender, age); 
		this.furColor = furColor;
	}

	public FurColor getFurColor(){
		return this.furColor;
	}

	@Override
	public boolean isMammal() {
		return true;
	}

	@Override
	public String makeSound() {
		return "Meow";
	}

	@Override
	public String move() {
		return "Walking";
	}
}


