package com.java.dsa.array.basics;

public class LinSearchinRange {
		public static void main(String[] args) {
			
			int[] arr = {2,62,746,15,73,347,74,255,73,2,734,3};
			
			int target = 63;
			
			System.out.println(range(arr,target,3,8));
		}
		
		static int range(int[] arr, int target,int start,int end)
		{
			if(arr.length==0)
				return -1;
			
			for(int i = start;i<=end;i++)
			{
				if(target == arr[i])
					return i;
			}
			
			return -1;
		}
		
}
