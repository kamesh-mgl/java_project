package com.java.array.problems;

public class BinarySearch {

	public static void main(String[] args) {
		
		int[] arr = {1,2,5,7,9,12,15,19,21};
		int target = 5;
		System.out.println(search1(arr,target));
		System.out.println(search2(arr,target,0,arr.length-1));
	}
	public static int search1(int[]arr,int target)
	{
		int start = 0;
		int end = arr.length-1;
		
		while(start<=end)
		{
			int mid = (start+end)/2;
			if(arr[mid]==target) return mid;
			else if (target<arr[mid]) end = mid-1;
			else start = mid+1;
		}
		return -1;
	}
	
	//recursion
	public static int search2(int[] arr,int target,int start,int end)
	{
		if(start>end)return -1;
		int mid = (start+end)/2;
		
		if(arr[mid]==target)return mid;
		else if (target<arr[mid]) end = mid-1;
		else start = mid+1;
		return search2(arr,target,start,end);
	}
}
