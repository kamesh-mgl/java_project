package com.java.dsa.searching;

public class LinearSearch {
	public static void main(String[] args) {

		int[] arr = { -43, -32, -17, 0, 2, 5, 7, 9, 12, 13, 19, 25, 47, 65, 84, 98 };
		int target = 98;
		int ans=search(arr,target);
		System.out.println(ans);
	}
	
	public static int search(int[] arr,int target)
	{
		for(int i = 0;i<arr.length;i++)
		{
			if(target == arr[i])
				return i;
		}
		return -1;
	}
}
