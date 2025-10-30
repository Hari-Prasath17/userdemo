package abstraction;

public class MainClass {
	public static void main(String[] args) {
		
		 GameCharacter warrior = new Warrior();
	        GameCharacter mage = new Mage();

	        
	        System.out.println("=== Warrior Actions ===");
	        warrior.attack();
	        warrior.defend();

	        System.out.println("\n=== Mage Actions ===");
	        mage.attack();
	        mage.defend();
	}

}
