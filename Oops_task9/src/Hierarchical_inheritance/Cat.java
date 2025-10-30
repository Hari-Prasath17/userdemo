package Hierarchical_inheritance;

public class Cat extends Animal {
	Cat(String name){
		super(name);
	}
	
	@Override
	void makeSound() {
		System.out.println(name + "Says: meow uhhh");
	}
	
}
