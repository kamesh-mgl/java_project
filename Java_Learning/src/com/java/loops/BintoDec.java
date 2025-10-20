package com.java.loops;

import java.util.Scanner;

public class BintoDec {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number:");
		int n = sc.nextInt();
		int dec=0;
		int i = 1;
		while(n>0)
		{
			dec =(n%10)*i+dec;
			n/=10;
			i=i*2;
		}
		System.out.println("binary value is "+ dec);
	}
}
