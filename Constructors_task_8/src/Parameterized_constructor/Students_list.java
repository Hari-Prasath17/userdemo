package Parameterized_constructor;

class Students_list {

	// Fields
    String name;
    int rollNumber;
    char grade;

    // Parameterized Constructor
    Students_list(String name, int rollNumber, char grade) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.grade = grade;
    }

    // Method to display student details
    void displayDetails() {
        System.out.println("Name       : " + name);
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Grade      : " + grade);
    }

    public static void main(String[] args) {
        // Creating an object using parameterized constructor
        Students_list s1 = new Students_list("deva", 5821, 'A');

        // Calling displayDetails method
        s1.displayDetails();
    }
	
	
	
	
	
	
	
	
}
