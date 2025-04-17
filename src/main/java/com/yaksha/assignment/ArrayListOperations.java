package com.yaksha.assignment;

import java.util.ArrayList;

public class ArrayListOperations {

	public static void main(String[] args) {
		// **Creating an ArrayList**
		ArrayList<String> arrayList = new ArrayList<>();

		// **Adding items to ArrayList**
		arrayList.add("Item1");
		arrayList.add("Item2");
		arrayList.add("Item3");
		arrayList.add("Item4");
		System.out.println("ArrayList after adding items: " + arrayList);

		// **Accessing an item in ArrayList**
		String accessedItem = arrayList.get(2);
		System.out.println("Accessed item at index 2: " + accessedItem);

		// **Changing an item in ArrayList**
		arrayList.set(1, "ChangedItem");
		System.out.println("ArrayList after changing item at index 1: " + arrayList);

		// **Removing an item from ArrayList**
		arrayList.remove(3); // Removes "Item4"
		System.out.println("ArrayList after removing item at index 3: " + arrayList);

		// **Finding size of ArrayList**
		int size = arrayList.size();
		System.out.println("Size of ArrayList: " + size);

		// **Looping through an ArrayList**
		System.out.println("Looping through ArrayList:");
		for (String item : arrayList) {
			System.out.println("Item: " + item);
		}
	}
}
