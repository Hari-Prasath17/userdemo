package employs_2;

public class Intern extends Employee {
	int duration; // in months

    Intern(String name, int id, int duration) {
        super(name, id);
        this.duration = duration;
    }

    @Override
    void displayDetails() {
        System.out.println("Intern Name: " + name);
        System.out.println("Intern ID: " + id);
        System.out.println("Duration: " + duration + " months");
    }
}
