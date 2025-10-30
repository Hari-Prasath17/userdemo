package abstraction;

public class Mage extends GameCharacter {
	
	 @Override
	    void attack() {
	        System.out.println("Mage attacks with a fireball!");
	    }

	    @Override
	    void defend() {
	        System.out.println("Mage creates a magical barrier!");
	    }
}
