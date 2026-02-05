package com.work.javastreams;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.stream.Stream;

public class UsesOfStream {

	public static void main(String args[]) {

		// We have to count number of name where name starts with A
		ArrayList<String> names = new ArrayList<>();
		names.add("Ravi");
		names.add("Chouhan");
		names.add("Abhijeet");
		names.add("Sagar");
		names.add("Ashwin");

		// regularMethod(names);
		streamMethod(names);

	}

	public static void regularMethod(ArrayList<String> names) {

		for (String name : names) {

			if (name.startsWith("A")) {
				System.out.println(name);
			}
		}
	}

	public static void streamMethod(ArrayList<String> names) {

		names.stream().filter(s -> s.startsWith("A")).forEach(s -> System.out.println(s));

		Long count = Stream.of("Ravi", "Ashwin", "Aarush", "Amaira").filter(s -> {

			return s.startsWith("A");
		}).count();
		
		System.out.println(count);
		
		//names.stream().map(s->s.toUpperCase()).forEach(s->System.out.println(s));
		//names.stream().filter(s->s.length()>4).limit(2).forEach(s->System.out.println(s));
		names.stream().filter(s->s.startsWith("A")).map(s->s.toUpperCase()).sorted().forEach(s->System.out.println(s));
	}

}
