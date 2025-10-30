package employs_2;

public class Manager extends Employee {
	String department;

    Manager(String name, int id, String department) {
        super(name, id);
        this.department = department;
    }

    @Override
    void displayDetails() {
        System.out.println("Manager Name: " + name);
        System.out.println("Manager ID: " + id);
        System.out.println("Department: " + department);
    }
}
