package com.java.recursion;

import java.util.Scanner;
public class Prime {
		public static void main(String[] args) {
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter a number:");
			int n = sc.nextInt();	
			if (prime(n,n/2)) System.out.println("Prime number");
			else System.out.println("Not a Prime number");
		}
		
		public static boolean prime(int n,int m)
		{
			if(m==1) return true;
			if(n<=1 || n%m==0) return false;
			return prime(n,m-1);
		}
}
