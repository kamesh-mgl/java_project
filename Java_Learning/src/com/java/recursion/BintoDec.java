package com.java.recursion;

import java.util.Scanner;

public class BintoDec {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number:");
		int n = sc.nextInt();
		int dec = bintodec(n,0,1);
		System.out.println("Decimal value is "+dec);
	}
	
	public static int bintodec(int n,int dec,int i)
	{
		if(n==0) return dec;
		
		return bintodec(n/10,(n%10)*i + dec,i*2);
	}
}
