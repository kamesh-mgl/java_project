package com.java.dsa.strings;

import java.util.Arrays;
import java.util.Scanner;

public class ReverseString {
		public static void main(String[] args) {
			
			Scanner sc = new Scanner (System.in);
			System.out.println("Enter a String:");
			String str = sc.nextLine();
//			String str = "rahul";
			System.out.println(str);
			char[] arr = str.toCharArray();
			String st = reverse(arr);
			System.out.println(st);
			System.out.println(st.getClass().getName());
			
			
		}
		
		public static String reverse(char[] arr)
		{
			int start = 0;
			int end = arr.length-1;
			
			while(start<=end)
			{
				swap(arr,start,end);
				start++;
				end--;
			}
			
			return new String(arr);
		}

		private static void swap(char[] arr, int start, int end) {
			
			char temp = arr[start];
			arr[start]= arr[end];
			arr[end]=temp;
		}
		
		
}
