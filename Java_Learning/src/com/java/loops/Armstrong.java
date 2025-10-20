package com.java.loops;

import java.util.Scanner;

public class Armstrong {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number:");
		int n = sc.nextInt();
		int l = (n+"").length();
		System.out.println(l);
		int m = n;
		int sum = 0;
		
		
		while(n>0)
		{
			sum = sum + (int)Math.pow(n%10,l);
			n/=10;
		}
		
		if(sum==m)
			System.out.println("ArmStrong number");
		else
			System.out.println("Not a ArmStrong number");
		
	}
}
