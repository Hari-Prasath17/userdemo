package collection_list;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.TreeSet;



public class Set {
	public static void main(String[] args) {
		// HashSet task
        HashSet<String> cities = new HashSet<>();
        cities.add("New York");
        cities.add("London");
        cities.add("Tokyo");
        cities.add("Paris");
        cities.add("Sydney");

        System.out.println("HashSet of cities: " + cities);

        // LinkedHashSet task
        LinkedHashSet<String> carBrands = new LinkedHashSet<>();
        carBrands.add("Toyota");
        carBrands.add("Honda");
        carBrands.add("BMW");
        carBrands.add("Mercedes");
        carBrands.add("Audi");

        System.out.println("LinkedHashSet of car brands: " + carBrands);

        // TreeSet task
        TreeSet<Integer> numbers = new TreeSet<>();
        numbers.add(50);
        numbers.add(10);
        numbers.add(30);
        numbers.add(20);
        numbers.add(40);

        System.out.println("TreeSet of numbers: " + numbers);
	}

}
