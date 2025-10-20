package com.java.dsa.searching;

//the length of the array is infinite so we are not using the length method
//instead of that we are increasing the size of the searching space exponentially like 2,4,8,16
public class InfiniteArray {

	public static void main(String[] args) {
		
		int[] arr = {1,2,3,4,5,6,8,9,12,15,19,21,25,28,20,31,34,42,47,50,51,55,59,66,68,69,71,73,75,80,84,};
		int target = 34343;
		System.out.println(ans(arr,target));
	}
	
	public static int ans(int[] nums,int target)
	{
		int start = 0;
		int end = 1;
		// this code is to increase the box size
		//once the target is less than arr[end] loop breaks and binarysearch is performed
		while(target>nums[end])
		{
			int newstart = end+1;
			end = end + (end-start+1)*2;
			start = newstart;
		}
		return binarySearch(nums,target,start,end);
	}
	
	public static int binarySearch(int[] nums,int target,int start,int end)
	{
		
		while(start<=end)
		{
			int mid = (start+end)/2;
			if(target<nums[mid])
				end = mid-1;
			else if(target>nums[mid])
				start = mid+1;
			else
				return mid;
		}
		return -1;
	}
}
