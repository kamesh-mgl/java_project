package com.java.array.problems;

import java.util.Arrays;

public class PascalTriangle {
	public static void main(String[] args) {
		
		int n = 7;
		int[][] arr = new int[n][];
		int sp = n-1;
		isPascal(arr);
		//System.out.println(Arrays.toString(arr[6]));
		
		for(int i = 0;i<arr.length;i++)
		{
			for(int j = 0;j<=sp;j++)
			{
				System.out.print(" ");
			}
			
			for(int k = 0;k<arr[i].length;k++)
			{
				System.out.print(arr[i][k] + " ");
			}
			sp--;
			System.out.println();
		}
	}
	
	public static void isPascal(int[][] arr)
	{
		for(int i = 0;i<arr.length;i++)
		{
			arr[i] = new int[i+1];
			
			for(int j = 0;j<arr[i].length;j++)
			{
				if(j==0 || i==j)
					arr[i][j] = 1;
				else
				arr[i][j] = arr[i-1][j-1] + arr[i-1][j];
			}
			
		}
	}
	
}
