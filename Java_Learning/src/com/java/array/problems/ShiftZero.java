package com.java.array.problems;

import java.util.Arrays;

public class ShiftZero {

	public static void main(String[] args) {
		
		int[] arr1 = {1,0,3,0,8,0,5,0,6};
		int[] arr2 = new int[arr1.length];
		//System.out.println(Arrays.toString(right(arr1,arr2,0)));
		System.out.println(Arrays.toString(left(arr1,arr2,arr1.length-1)));
	}
	
	//right zero shift
	
	public static int[] right(int[] arr,int[] arr1,int count)
	{
		for(int i = 0;i<arr.length;i++)
		{
			if(arr[i]!=0) arr1[count++]=arr[i];
		}
		return arr1;
	}
	
	//left zero shift
	
	public static int[] left(int[] nums,int[] nums1,int count)
	{
		for(int i = 0;i<nums.length;i++)
		{
			if(nums[i]!=0) nums1[count--]=nums[i];
		}
		return nums1;
	}
}
