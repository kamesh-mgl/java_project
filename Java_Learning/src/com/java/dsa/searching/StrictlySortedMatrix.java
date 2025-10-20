package com.java.dsa.searching;

import java.util.Arrays;

// searching an element in a matrix by converting it into a 1d array and applying binary search
public class StrictlySortedMatrix {

	public static void main(String[] args) {

		int[][] matrix = { 
				{ 1, 2, 3, 4 }, 
				{ 5, 6, 7, 8 }, 
				{ 9, 10, 11, 12 }, 
				{ 13, 14, 15, 16 }, 
				};
		int target = 16;
		
		int[] arr = new int[matrix.length*matrix[0].length];
		int index = 0;
		
		for(int row = 0;row<matrix.length;row++)
		{
			for(int col = 0;col<matrix[row].length;col++)
			{
				arr[index] = matrix[row][col];
				index++;
			}
		}
		System.out.println(Arrays.toString(arr));
		System.out.println(search(arr,target));
	}
	public static int search(int[] arr,int target)
	{
		int start = 0;
		int end = arr.length-1;
		
		while(start<=end)
		{
			int mid = start +(end-start)/2;
			if(target == arr[mid])
				return mid;
			else if(arr[mid]<target)
				start = mid+1;
			else
				end = mid -1;
		}
		return -1;
	}
}
