package com.java.dsa.array.basics;

public class Max2DArray {
		public static void main(String[] args) {
			
			int[][] arr = {
					{1,43,62,33,65,1},
					{34,541,232,136},
					{54,12,742,-42,412},
					{2,4,6,7,8,0,4,9}
			};
			
			System.out.println(max2(arr));
		}
		
		
		//max using normal for loop
		
		static int max(int[][] arr)
		{
			int max = Integer.MIN_VALUE;
			for(int row = 0;row<arr.length;row++)
			{
				for(int col = 0; col<arr[row].length;col++)
				{
					if(arr[row][col]>max)
						max = arr[row][col];
				}
			}
			return max;
		}
		
		//max using for each loop
		
		static int max2(int[][] arr)
		{
			int max = Integer.MIN_VALUE;
			for(int[] ints :arr)
			{
				for(int ele: ints)
				{
					if(ele>max)
						max = ele;
				}
			}
			return max;
		}
}

