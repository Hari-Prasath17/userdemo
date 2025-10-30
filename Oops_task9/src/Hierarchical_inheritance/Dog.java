package Hierarchical_inheritance;

public class Dog extends Animal {
	Dog(String name){
		super(name);
	}
	
@Override
 void makeSound() {
	System.out.println(name + " Says: Bark, wow uhh");
  }
		
}
