package com.java.array.problems;

public class LinearSearch {

	public static void main(String[] args) {
		
		
		int[]arr = {2,4,7,9,12,14,17,18};
		int target = 18;
		System.out.println(search(arr,target));
	}
	public static int search(int[] arr , int target)
	{
		for(int i = 0;i<arr.length;i++)
		{
			if(arr[i]==target) return i;
		}
		return -1;
		
	}
}
