package method;

public class Swap_method {
	public static void swap(int a, int b) {
        System.out.println("Before Swap: a = " + a + ", b = " + b);

        int temp = a;  // Store value of a
        a = b;         // Assign b to a
        b = temp;      // Assign stored value to b

        System.out.println("After Swap: a = " + a + ", b = " + b);
    }

    public static void main(String[] args) {
        int x = 57;
        int y = 34;

        swap(x, y);
    }

}
