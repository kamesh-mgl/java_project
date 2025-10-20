package com.java.array.problems;

public class SecondMaxMin {

	public static void main(String[] args) {
		
		int[] arr = {18,3,5,8,23,1};
		System.out.println(max(arr));
		System.out.println(min(arr));
	}
	
	public static int max(int[] arr)
	{
		int max1 = Integer.MIN_VALUE;
		int max2 = max1;
		for(int n:arr)
		{
			if(n>max1)
			{
				max2 = max1;
				max1 = n;
			}
			else if (n>max2 && n!=max1)
				max2 = n;
		}
		return max2;
	}
	
	public static int min(int[] arr)
	{
		int min1 = Integer.MAX_VALUE;
		int min2 = min1;
		for(int n:arr)
		{
			if(n<min1)
			{
				min2 = min1;
				min1 = n;
			}
			else if (n<min2 && n!=min1)
				min2 = n;
		}
		return min2;
	}
}
