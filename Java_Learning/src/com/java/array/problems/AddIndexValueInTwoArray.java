package com.java.array.problems;

import java.util.Arrays;

public class AddIndexValueInTwoArray {

	public static void main(String[] args) {

		int[] arr = { 1, 2, 3, 4, 5 };
		int[] nums = { 1, 2, 3, 4, 5, 6, 7, 8 };
		int n = arr.length<nums.length? arr.length:nums.length;
		
		for(int i = 0;i<n;i++)
		{
			if(arr.length>nums.length) arr[i]+=nums[i];
			else nums[i]+=arr[i];
		}
		nums = arr.length>nums.length? arr:nums;
		System.out.println(Arrays.toString(nums));

	}
}
