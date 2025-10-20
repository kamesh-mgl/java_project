package com.java.array.problems;

public class SpiralPattern {

	public static void main(String[] args) {
		int n = 9;
		int[][] arr = new int[n][n];
		int row = 0;
		int col = -1;
		int value = n/2+1;
		char dir = 'r';
		
		for(int i = 1;i<=n*n;i++)
		{
			switch (dir)
			{
			case 'r':
			{
				col++;
				arr[row][col] = value;
				if(col==arr.length-1 || arr[row][col+1]!=0)
					dir = 'd';
			}break;
			case 'd':
			{
				row++;
				arr[row][col] = value;
				if(row==arr.length-1 || arr[row+1][col]!=0)
					dir = 'l';
			}break;
			case 'l':
			{
				col--;
				arr[row][col] = value;
				if(col==0 || arr[row][col-1]!=0)
					dir = 'u';
			}break;
			case 'u':
			{
				row--;
				arr[row][col] = value;
				if(arr[row-1][col]!=0)
					{
					dir = 'r';
					value--;
					}
				
			}break;
			
			}
			
		}
		
		for(int i = 0;i<arr.length;i++)
		{
			for(int j = 0;j<arr[i].length;j++)
			{
				System.out.print(arr[i][j]+" ");
			}
			System.out.println();
		}
	}
}
