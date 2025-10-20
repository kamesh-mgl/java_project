package com.java.loops;

import java.util.Scanner;

public class PrimeorNot {
		public static void main(String[] args) {
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter a number:");
			int n = sc.nextInt();
			boolean flag = true;
			
			for(int i = 2;i<=n/2;i++)
			{
				if(n%i==0)
				{
					flag=false;
					break;
				}
			}
			
			if(n>=2 && flag) System.out.println("Prime number");
			else System.out.println("Not a Prime number");
		}
}
