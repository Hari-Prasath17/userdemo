package employs_2;

public class Employee {
	 String name;
	    int id;

	    Employee(String name, int id) {
	        this.name = name;
	        this.id = id;
	    }

	    void displayDetails() {
	        System.out.println("Employee Name: " + name);
	        System.out.println("Employee ID: " + id);
	    }
}
