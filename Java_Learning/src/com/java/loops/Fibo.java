package com.java.loops;

import java.util.Scanner;

public class Fibo {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number:");
		int n = sc.nextInt();
		int m = sc.nextInt();
		int a=0,b=1,c;
		int count=0;
		
		// upto nth number
		
//		for(int i=1;i<=n;i++)
//		{
//			System.out.println(a);
//			c=a+b;
//			a=b;
//			b=c;
//		}
		
		//nth fibonacci number
		
//		while(true)
//		{
//			count++;
//			if(count==n)
//			{
//				System.out.println(a);
//				break;
//			}
//			c=a+b;
//			a=b;
//			b=c;
//		}
		
		//in a range
		
//		while(a<m)
//		{
//			if(a>n)
//				System.out.println(a);
//			c=a+b;
//			a=b;
//			b=c;
//			
//		}
		
		//upto a given number
		
		while(a<=n)
		{
			System.out.println(a);
			c=a+b;
			a=b;
			b=c;
		}
	}
}
