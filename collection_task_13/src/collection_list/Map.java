package collection_list;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.TreeMap;



public class Map {
	public static void main(String[] args) {
		
	// HashMap task
    HashMap<Integer, String> hashMap = new HashMap<>();
    hashMap.put(3, "Apple");
    hashMap.put(1, "Banana");
    hashMap.put(5, "Mango");
    hashMap.put(2, "Orange");
    hashMap.put(4, "Grapes");

    System.out.println("HashMap: " + hashMap);

    // LinkedHashMap task
    LinkedHashMap<Integer, String> linkedHashMap = new LinkedHashMap<>();
    linkedHashMap.put(3, "Toyota");
    linkedHashMap.put(1, "Honda");
    linkedHashMap.put(5, "BMW");
    linkedHashMap.put(2, "Mercedes");
    linkedHashMap.put(4, "Audi");

    System.out.println("LinkedHashMap: " + linkedHashMap);

    // TreeMap task
    TreeMap<Integer, String> treeMap = new TreeMap<>();
    treeMap.put(3, "Red");
    treeMap.put(1, "Blue");
    treeMap.put(5, "Green");
    treeMap.put(2, "Yellow");
    treeMap.put(4, "Black");

    System.out.println("TreeMap: " + treeMap);

}
}