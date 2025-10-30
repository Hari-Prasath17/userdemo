package employs_2;

public class Developer extends Employee {
	 String programmingLanguage;

	    Developer(String name, int id, String programmingLanguage) {
	        super(name, id);
	        this.programmingLanguage = programmingLanguage;
	    }

	    @Override
	    void displayDetails() {
	        System.out.println("Developer Name: " + name);
	        System.out.println("Developer ID: " + id);
	        System.out.println("Programming Language: " + programmingLanguage);
	    }

}
