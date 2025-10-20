package com.java.loops;

import java.util.Scanner;

public class DectoBin {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number:");
		int n = sc.nextInt();
		int bin=0;
		int i = 1;
		while(n>0)
		{
			bin =(n%2)*i+bin;
			n/=2;
			i=i*10;
		}
		System.out.println("binary value is "+ bin);
		
//		String str = "";
//		while(n>0)
//		{
//			str = (n%2)+str;
//			n/=2;
//		}
//		System.out.println("binary value is "+ str);
	}
}
