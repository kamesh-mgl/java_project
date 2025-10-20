package com.java.dsa.array.basics;

public class MIn_Max {
	public static void main(String[] args) {
		
		int[] arr = {1,5,34,-26,233,53,14,452,-29,90};
		System.out.println(min(arr));
		System.out.println(max(arr));
		
	}
	
	//min element in an array:
	static int min(int[] arr)
	{
		int min = arr[0];
		
		for(int i = 1;i<arr.length;i++)
		{
			if(arr[i]<min)
				min=arr[i];
		}
		return min;
	}
	
	//max element in an array:
	static int max(int[] arr)
	{
		int max = arr[0];
		
		for(int i = 1;i<arr.length;i++)
		{
			if(arr[i]>max)
				max=arr[i];
		}
		return max;
	}
}
