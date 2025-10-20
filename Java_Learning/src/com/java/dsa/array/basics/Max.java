package com.java.dsa.array.basics;

import java.util.Arrays;

public class Max {

	public static void main(String[] args) {
		int[] arr = {1,43,3,434,5,6,7};
		
		
		System.out.println(max(arr));
	}

	private static int max(int[] arr) {
		
		int max=arr[0];
		for(int i=1;i<arr.length;i++)
		{
			if(arr[i]>max)
				max=arr[i];
		}
		return max;
	}
}
