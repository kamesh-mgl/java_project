package com.java.dsa.searching;

public class Ceiling {
		public static void main(String[] args) {
			
			int[] arr = {2,3,5,6,8,9,12,15,18};
			
			int target = 20;
			System.out.println(ceiling(arr,target));
		}
		
		public static int ceiling(int[] arr,int target)
		{
			
			
			int start = 0;
			int end = arr.length-1;
			if(target > arr[end])
				return -1;
			
			while(start<=end)
			{
				int mid = (start+end)/2;
				
				if(target == arr[mid])
					return arr[mid];
				else if (target>arr[mid])
				{
					start = mid + 1;
				}
				else
					end = mid-1;
			}
			return arr[start];
		}
}
