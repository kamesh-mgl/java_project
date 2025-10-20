package com.java.dsa.array.basics;

import java.util.Arrays;
import java.util.Scanner;

public class Array2d {
		public static void main(String[] args) {
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter the values to arrray");
			int[][] arr = new int[4][4];
			
			for(int row = 0;row<arr.length;row++)
			{
				for(int col = 0 ; col<arr[row].length;col++)
				{
					arr[row][col] = sc.nextInt();
				}
			}
			
			for(int i=0;i<arr.length;i++)
			{
				System.out.println(Arrays.toString(arr[i]));
			}
		}
}
