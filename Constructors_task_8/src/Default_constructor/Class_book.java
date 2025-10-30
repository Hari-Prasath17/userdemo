package Default_constructor;

 class Book{
	// Fields
    String title;
    String author;
    double price;

    // Constructor
    Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }

    // Method to display book details
    void displayDetails() {
        System.out.println("Book Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price: " + price);
        System.out.println();
    }

    public static void main(String[] args) {
        // Creating book objects
        Book b1 = new Book("Java Programming", "James Gosling", 499.99);
        Book b2 = new Book("Effective Java", "Joshua Bloch", 899.50);

        // Displaying details
        b1.displayDetails();
        b2.displayDetails();
    }	
	
}
