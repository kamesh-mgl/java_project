package com.java.dsa.array.basics;

public class EvenDigits {
		public static void main(String[] args) {
			
			int[] arr = {21,43,5673,4121,31};
			System.out.println(search(arr));
			
		}
		
		static int search(int[] arr)
		{
			int count=0;
			for(int i = 0 ; i<arr.length;i++)
			{
				if(even(arr[i]))
					count++;
			}
			return count;
		}
		
		static boolean even(int i)
		{
			return digits(i)%2==0;
			
		}
		
		static int digits(int n)
		{
			return (n+"").length();
		}
}
