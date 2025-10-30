package Default_constructor;

  class Dream_book {
	    // Fields
	    String title;
	    String author;
	    double price;

	    // Default Constructor
	    Dream_book() {
	        title = "Dreams";
	        author = "God";
	        price = 5.6;
	    }

	    // Method to display book details
	    void displayDetails() {
	        System.out.println("Title: " + title);
	        System.out.println("Author: " + author);
	        System.out.println("Price: " + price);
	        System.out.println();
	    }

	    public static void main(String[] args) {
	        // Creating a book object using default constructor
	    	
	        Dream_book b = new Dream_book();
	        b.displayDetails();
	    }
	
	}
