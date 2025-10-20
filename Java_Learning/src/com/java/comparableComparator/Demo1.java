package com.java.comparableComparator;

import java.util.Arrays;

public class Demo1 {

	public static void main(String[] args) {

		Circle[] a = { new Circle(30), new Circle(20), new Circle(50), new Circle(10) };
		Arrays.sort(a);
		for (Circle n : a) {
			System.out.println(n);
		}
	}
}
