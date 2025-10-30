package single_inheritance;

public class Employee extends Person {
	int employeeId;

    // Constructor to initialize Employee details (including Person details)
    Employee(String name, int age, int employeeId) {
        super(name, age);  // Calling parent class constructor
        this.employeeId = employeeId;
    }

    // Method to display employee info
    void displayEmployeeInfo() {
        super.displayInfo(); // Calling parent class method
        System.out.println("Employee ID: " + employeeId);
    }

    public static void main(String[] args) {
        Employee emp = new Employee("Jackie ", 25, 1023);
        emp.displayEmployeeInfo();
    }

}
