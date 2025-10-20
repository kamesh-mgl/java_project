package com.java.loops;

import java.util.Scanner;

public class Strong {
		public static void main(String[] args) {
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter a number:");
			int st = sc.nextInt();
			int end = sc.nextInt();
			
			
			for(int i = st;i<=end;i++)
			{
				int sum = 0;
				int n =i;
			while(n>0)
			{
				int prod = 1;
				
				for(int j = 1;j<=n%10;j++)
				{
					prod = prod*j;
				}
				sum= sum+prod;
				n/=10;
			}
			
			if(sum==i)
				System.out.println(sum);
			}
		}
}
