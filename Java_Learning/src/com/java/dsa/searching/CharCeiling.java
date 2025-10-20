package com.java.dsa.searching;

public class CharCeiling {
	public static void main(String[] args) {
		
		char[] arr = {'a','c','e','h','k','m','p','r','u','y'};
		
		char target = 'd';
		System.out.println(ceiling(arr,target));
	}
	
	public static char ceiling(char[] arr,char target)
	{
		
		
		int start = 0;
		int end = arr.length-1;
		
		while(start<=end)
		{
			int mid = (start+end)/2;
			
			

			if (target<arr[mid])
			{
				end = mid-1;
			}
			else
				start = mid + 1;
		}
		return arr[start%arr.length];
	}
}
