package com.java.dsa.array.basics;

import java.util.Arrays;

public class Swap {

		public static void main(String[] args) {
			int[] arr = {1,2,3,4,5,6,7};
			
			swap(arr,4,2);
			
			System.out.println(Arrays.toString(arr));
		}

		private static void swap(int[] arr, int i, int j) {
			
			int temp = arr[i];
			arr[i]=arr[j];
			arr[j]=temp;
			
			
		}
}
