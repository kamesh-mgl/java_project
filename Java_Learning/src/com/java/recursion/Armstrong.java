package com.java.recursion;

import java.util.Scanner;

public class Armstrong {
		public static void main(String[] args) {
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter a number");
			int st = sc.nextInt();
			int end = sc.nextInt();
			range(st,end);
		}
		
		public static void range(int st,int end)
		{
			if(st>end) return;
			
			int m = st;
			int l = (st+"").length();
			int sum = 0;
			
			if(armStrong(st,m,l,sum))
			System.out.println(st);
			
			 range(st+1,end);
		}
		
		public static boolean armStrong(int n,int m,int l,int sum)
		{
			if(n==0) return m==sum;
			
			return armStrong(n/10,m,l,sum+(int)Math.pow(n%10,l));
			
			
		}
}
