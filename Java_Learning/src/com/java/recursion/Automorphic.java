package com.java.recursion;
import java.util.Scanner;

public class Automorphic {
		public static void main(String[] args) {
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter a number");
			int n = sc.nextInt();
			
			if(auto(n,n*n)) System.out.println("Automorphic number");
			else System.out.println("Not an Automorphic number");
		}

		private static boolean auto(int n, int m) {
			
			if(n==0) return true;
			
			if(n%10 != m%10) return false;
			
			return auto(n/10,m/10);
			
		}
}
