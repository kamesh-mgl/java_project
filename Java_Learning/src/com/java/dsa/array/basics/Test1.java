package com.java.dsa.array.basics;

import java.util.Arrays;
import java.util.Scanner;
public class Test1 {
		public static void main(String[] args) {
			int[] arr = new int[5];
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter the values:");
			for(int i=0;i<arr.length;i++)
			{
				arr[i]= sc.nextInt();
			}
//			for(int num1 : arr)
//			{
//				System.out.print(arr[num1]+" ");
//			}
			
			System.out.println(Arrays.toString(arr));

		}
		
}
