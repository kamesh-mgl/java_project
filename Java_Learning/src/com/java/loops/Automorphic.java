package com.java.loops;

import java.util.Scanner;

public class Automorphic {
		public static void main(String[] args) {
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter a number:");
			int n = sc.nextInt();
			int m = n*n;
			boolean flag = true;
			while(n>0)
			{
				if(n%10!=m%10)
				{
					flag = false;
					break;
				}
				n/=10;
				m/=10;
			}
			
			if(flag)
				System.out.println("Automorphic number");
			else
				System.out.println("Not an Automorphic nubmer");
			
		}
}
