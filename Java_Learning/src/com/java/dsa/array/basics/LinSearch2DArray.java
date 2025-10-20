package com.java.dsa.array.basics;

import java.util.Arrays;

public class LinSearch2DArray {
		
	public static void main(String[] args) {
		
		int[][] arr = {
				{1,43,62,33,65,1},
				{34,541,232,136},
				{54,12,742,-42,412},
				{2,4,6,7,8,0,4,9}
		};
		int target = 9;
		int[] ans = search(arr,target);
		System.out.println(Arrays.toString(ans));
	}

	private static int[] search(int[][] arr, int target) {
		
		for(int row = 0;row<arr.length;row++)
		{
			for(int col = 0; col<arr[row].length;col++)
			{
				if(arr[row][col]==target)
				return new int[] {row,col};
			}
			
		}
		return new int[] {-1,-1};
		
	}
}
