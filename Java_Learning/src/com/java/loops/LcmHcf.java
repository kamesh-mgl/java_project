package com.java.loops;

import java.util.Scanner;

public class LcmHcf {
	public static void main(String[] args) {
		Scanner scn = new Scanner(System.in);
		System.out.println("Enter a number:");
		int n = scn.nextInt();
		int m = scn.nextInt();
		int large = n>m? n:m;
		int i = large;
		while(true)
		{
			if(large%n==0 && large%m==0)
				break;
			
			large = large + i;
		}
		
		System.out.println("Lcm is " + large);
		
		int small = n>m? m:n;
		while(true)
		{
			if(n%small==0 && m%small==0)
				break;
			
			small--;
		}
		
		System.out.println("Hcf is " + small);
		
		
	}
}
