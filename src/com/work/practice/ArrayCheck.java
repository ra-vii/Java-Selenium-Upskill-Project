package com.work.practice;

import java.util.ArrayList;
import java.util.List;

public class ArrayCheck {

	public static void main(String[] args) {

		double[] numbers = { 2.5, 9.0, 17.2, 5.0, 3.14 };

		System.out.println("First element: " + numbers[0]);
		System.out.println("Last element: " + numbers[numbers.length - 1]);

		System.out.println("Elements in reverse order: ");
		for (int i = numbers.length - 1; i >= 0; i--) {
			System.out.println(numbers[i]);
		}

		System.out.println("Total elements in the array: " + numbers.length);

		String[] names = { "Ravi", "Chouhan", "Rahul", "Shetty" };
		List<String> namesList = new ArrayList<>();
		for (String name : names) {
			namesList.add(name);
		}

		System.out.println(namesList);

	}

}
