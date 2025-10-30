package employs_2;

public class MainClass {
	public static void main(String[] args) {
		
		
		Employee e1 = new Manager("Rahul", 101, "Sales");
        Employee e2 = new Developer("Priya", 102, "Java");
        Employee e3 = new Intern("Vikram", 103, 6);

        e1.displayDetails();   // Calls Manager version
        System.out.println("------------------------");
        e2.displayDetails();   // Calls Developer version
        System.out.println("------------------------");
        e3.displayDetails();   // Calls Intern version
		
	
	}

}
