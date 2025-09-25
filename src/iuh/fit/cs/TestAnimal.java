/**
 * @description: TODO
 * @author: Bui Nguyen Thanh Phi
 * @version: 1.0
 * @created: Sep 4, 2025 8:29:12 PM
 */

package iuh.fit.cs;

public class TestAnimal {
	 public static void main(String[] args) {
	     Cat myCat = new Cat(Gender.FEMALE, 3, FurColor.PATTERN);
	     System.out.println("--- CAT INFORMATION ---");
	     System.out.println("Age: " + myCat.getAge());
	     System.out.println("Gender: " + myCat.getGender());
	     System.out.println("Fur Color: " + myCat.getFurColor());
	     System.out.println("Sound: " + myCat.makeSound());
	     System.out.println("Movement: " + myCat.move());
	     System.out.println("Is Mammal? " + myCat.isMammal());

	     System.out.println("\n-------------------------\n");

	     Fish myFish = new Fish(Gender.MALE, 1, HabitedWater.FRESHWATER);
	     System.out.println("--- FISH INFORMATION ---");
	     System.out.println("Age: " + myFish.getAge());
	     System.out.println("Gender: " + myFish.getGender());
	     System.out.println("Habitat: " + myFish.getHabitedWater());
	     System.out.println("Sound: " + myFish.makeSound());
	     System.out.println("Movement: " + myFish.move());
	     System.out.println("Is Mammal? " + myFish.isMammal());
	 }
	}

