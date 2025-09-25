/**
 * @description: TODO
 * @author: Bui Nguyen Thanh Phi
 * @version: 1.0
 * @created: Sep 4, 2025 8:29:23 PM
 */

package iuh.fit.cs;

public class Fish extends Animal {

	private HabitedWater habitedWater;

	public Fish(){
		super();
	}

	/**
	 * * @param gender
	 * @param age
	 * @param habitedWater
	 */
	public Fish(Gender gender, int age, HabitedWater habitedWater){
		super(gender, age);
		this.habitedWater = habitedWater;
	}

	public HabitedWater getHabitedWater(){
		return this.habitedWater;
	}

	/**
	 * * @param habitedWater
	 */
	public void setHabitedWater(HabitedWater habitedWater){
		this.habitedWater = habitedWater;
	}

	@Override
	public boolean isMammal() {
		return false; 
	}

	@Override
	public String makeSound() {
		return "Blub"; 
	}

	@Override
	public String move() {
		return "Swimming";
	}
}