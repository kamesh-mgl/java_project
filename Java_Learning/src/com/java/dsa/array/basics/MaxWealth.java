package com.java.dsa.array.basics;

public class MaxWealth {
		public static void main(String[] args) {
			
			int[][] arr = {
					{1,2,4},
					{4,2,3},
					{7,2,2},
					{1,8,5}
			};
			
			System.out.println(maxwealth(arr));
		}
		
		public static int maxwealth(int[][] arr)
		{
			int max = Integer.MIN_VALUE;
			
			for(int row = 0;row<arr.length;row++)
			{
				int sum = 0;
				for(int col = 0;col<arr[row].length;col++)
				{
					sum = sum + arr[row][col];
				}
				if(sum>max)
					max = sum;
			}
			return max;
		}
}
