package com.java.loops;

import java.util.Scanner;

public class PrimeRange {
		public static void main(String[] args) {
			
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter a number:");
			int st = sc.nextInt();
			int end= sc.nextInt();
			reverseRange(st,end);
				
		}
		

		public static void range(int st,int end)
		{
			for(int i = st;i<=end;i++)
			{
				boolean flag = true;
				if(i>=2)
				{
					for(int j=2;j<=i/2;j++)
					{
						if(i%j==0)
						{
							flag=false;
							break;
						}
					}
					if(i==2 || flag)System.out.println(i + " ");
				}
				
			}
		}
		
		public static void reverseRange(int st,int end)
		{
			for(int i = end;i>=st;i--)
			{
				boolean flag = true;
				if(i>=2)
				{
					for(int j=2;j<=i/2;j++)
					{
						if(i%j==0)
						{
							flag=false;
							break;
						}
					}
					if(i==2 || flag)System.out.println(i + " ");
				}
				
			}
		}
}
