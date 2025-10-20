package com.java.recursion;

import java.util.Scanner;

public class DectoBin {
		public static void main(String[] args) {
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter a number:");
			int n = sc.nextInt();
			int bin = dectobin(n,0,1);
			System.out.println("Decimal value is "+bin);
		}
		
		public static int dectobin(int n,int bin,int i)
		{
			if(n==0) return bin;
			
			return dectobin(n/2,(n%2)*i + bin,i*10);
		}
}
