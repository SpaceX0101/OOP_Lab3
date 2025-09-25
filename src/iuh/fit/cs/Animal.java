/**
 * @description: TODO
 * @version: 1.0
 * @created: Sep 4, 2025 8:29:17 PM
 */

package iuh.fit.cs;

public abstract class Animal {

	protected int age;
	protected Gender gender;

	public Animal(){

	}

	/**
	 * @param gender
	 * @param age
	 */
	public Animal(Gender gender, int age){
		this.gender = gender;
		this.age = age;
	}

	public int getAge(){
		return age;
	}

	public Gender getGender(){
		return gender;
	}

	public abstract boolean isMammal();

	public abstract String makeSound();

	public abstract String move();

	/**
	 * * @param age
	 */
	public void setAge(int age){
		this.age = age;
	}

	/**
	 * * @param gender
	 */
	public void setGender(Gender gender){
		this.gender = gender;
	}
}
