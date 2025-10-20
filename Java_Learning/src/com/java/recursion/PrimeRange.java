package com.java.recursion;

import java.util.Scanner;

public class PrimeRange {
		public static void main(String[] args) {
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter the range:");
			int n = sc.nextInt();	
			int m = sc.nextInt();
			primeRange(n,m);
		}
		
		public static void primeRange(int st,int end)
		{
			if(st>end) return;
			if(prime(st,st/2)) System.out.println(st + " ");
			primeRange(st+1,end);
		}
		public static boolean prime(int n, int m)
		{
			if(m==1) return true;
			if(n<=1 || n%m==0) return false;
			return prime(n,m-1);
		}
}
 