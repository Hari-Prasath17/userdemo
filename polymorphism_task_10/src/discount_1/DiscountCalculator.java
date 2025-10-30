package discount_1;

public class DiscountCalculator {
	
	// Discount using percentage
    double discount(double price, double percentage) {
        return price - (price * (percentage / 100));
    }

    // Discount using fixed amount
    double discount(double price, int discountAmount) {
        return price - discountAmount;
    }

    // Discount using quantity (Buy more → more discount)
    double discount(double price, double percentage, int quantity) {
        double totalPrice = price * quantity;
        return totalPrice - (totalPrice * (percentage / 100));
    }

}
