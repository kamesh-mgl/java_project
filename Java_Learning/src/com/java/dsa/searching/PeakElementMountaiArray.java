package com.java.dsa.searching;
// it is a combination of orders agnostic binary search,
//peak element in an mountain array and searching an element in a mountain array
public class PeakElementMountaiArray {
	public static void main(String[] args) {
		
		int[] arr = {1,2,3,4,6,5,3,2,0};
		int target = 2;
		int peak = peakElement(arr);
		System.out.println("Peak element = "+peak);
		
		int ans = search(arr,target,0,peak);
		if(ans==-1)
			ans = search(arr,target,peak+1,arr.length-1);
		System.out.println("Target is at "+ans);
		
	}
	
	public static int peakElement(int[] nums)
	{
		int start = 0;
		int end = nums.length-1;
		
		while(start<end)
		{
			int mid = start +(end-start)/2;
			
			if(nums[mid]<nums[mid+1])
			{
				start = mid+1;
			}
			else
			{
				end = mid;
			}
		}
		return start;
	}
	
	public static int search(int[] nums,int target,int start,int end)
	{
		boolean asc = nums[start]<nums[end];
		
		
		while(start<=end)
		{
			int mid = start +(end-start)/2;
			if(target == nums[mid])
				return mid;
			 if (asc) {
	                if (target > nums[mid]) {
	                	start = mid + 1;
	                } else {
	                    end = mid-1;
	                }
	            } else {
	                if (target > nums[mid]) {
	                    end = mid - 1;
	                } else {
	                    start = mid + 1;
	                }
	            }
		}
		return -1;
	}
}















