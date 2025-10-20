package com.java.array.problems;

import java.util.Arrays;

public class SelectionSort {

	public static void main(String[] args) {

		int[] arr = { 2, 7, 9, 4, 8, 1, 10, 13, 0 };
		sort(arr);
		System.out.println(Arrays.toString(arr));
	}

	public static void sort(int[] arr) {
		for (int i = 0; i < arr.length; i++) {
			int smallIndex = i;
			for (int j = i + 1; j < arr.length; j++) {
				if (arr[j] < arr[smallIndex])
					smallIndex = j;
			}
			int temp = arr[i];
			arr[i] = arr[smallIndex];
			arr[smallIndex] = temp;
		}
	}
}
