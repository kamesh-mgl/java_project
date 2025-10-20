package com.java.loops;

import java.util.Scanner;

public class NumberDiamond {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number:");

		int n = sc.nextInt();

		int star = 1;
		int space = n - 1;

		for (int i = 1; i <= n; i++) {
			int count = 1;
			for (int j = 0; j < space; j++) {
				System.out.print(" ");
			}

			for (int j = 1; j <= star; j++) {
				if (j > star / 2) {
					System.out.print(count);
					count--;
				} else {
					System.out.print(count);
					count++;
				}
			}
			
			if(i>n/2)
			{
				star -= 2;
				space++;
			}
			
			else
			{
				star+=2;
				space--;
			}
			System.out.println();
		}
	}
}
