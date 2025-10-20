package com.java.dsa.array.basics;

import java.util.Arrays;

public class Leetproblem27 {

	public static void main(String[] args) {
		int[] arr = { 3, 2, 2, 3 };
		int val = 2;
		int[] arr1 = new int[arr.length];
		System.out.println(arr.length);
		System.out.println(arr1.length);
		int count = 0;
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] == val)
				continue;
			else {
				arr1[count] = arr[i];
				count++;
			}

		}
		System.out.println(count);
		System.out.println(Arrays.toString(arr1));
	}
}
