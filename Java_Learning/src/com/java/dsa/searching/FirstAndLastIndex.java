package com.java.dsa.searching;

import java.util.Arrays;

public class FirstAndLastIndex {

	public static void main(String[] args) {
		
		int[] arr = {1,5,6,7,7,7,7,9,9,11,12};
		int target = 7;
		int[] ans = {-1,-1};
		
		ans[0] = search(arr,target,true);
		if(ans[0]!=-1)
		{
			ans[1] = search(arr,target,false);
		}
		System.out.println(Arrays.toString(ans));
	}
	
	static int search(int[] nums,int target,boolean flag)
	{
		int ans = -1;
		int start = 0;
		int end = nums.length-1;
		
		while(start<=end)
		{
			int mid = (start + end)/2;
			
			if(target<nums[mid])
				end = mid-1;
			else if(target>nums[mid])
				start = mid+1;
			else
			{
				ans = mid;
				if(flag)
				end = mid-1;
				else
					start = mid +1;
			}
		}
		return ans;
	}
}
