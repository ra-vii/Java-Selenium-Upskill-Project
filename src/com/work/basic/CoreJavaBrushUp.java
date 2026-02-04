package com.work.basic;

import java.util.ArrayList;

public class CoreJavaBrushUp {

	public static void main(String[] args) {
		

		ArrayList<String> arr = new ArrayList<>();
		String s = "ravi Chouhan is here";

		String [] s1 =s.split(" ");
		for(String s2 : s1)
			System.out.println(s2);
		arr.add("Ravi");
		arr.add("chouhan");
		System.out.println(arr);
		arr.remove(1);

		System.out.println(arr);
		if(arr.contains("Ravi")) {
			System.out.println();
		}
		
		
	}
		
	}

