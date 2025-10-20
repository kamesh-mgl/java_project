package com.java.loops;

import java.util.Scanner;

public class LargestPrime {
		public static void main(String[] args) {
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter a number:");
			int st = sc.nextInt();
			int end = sc.nextInt();
			int count=0;
			
			for(int i = end;i>=st;i--)
			{
				boolean flag = true;
				
				for(int j = 2;j<=i/2;j++)
				{
					if(i%j==0)
					{
						flag = false;
						break;
					}
				}
				if(flag)
					count++;
				if(count==3)
				{
					System.out.println(i);
					break;
				}
			}
			System.out.println("loop over");
		}
}
