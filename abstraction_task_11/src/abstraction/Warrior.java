package abstraction;

public class Warrior extends GameCharacter {
	@Override
	void attack() {
		System.out.println("Warrior attacks with a sword !");
	}
    
	@Override
	void defend() {
		System.out.println("Warrior blocks with a shield");
	}
}
