package com.java.dsa.array.basics;

import java.util.ArrayList;
import java.util.Scanner;

public class Arraylist {
		public static void main(String[] args) {
			
//			Scanner sc = new Scanner(System.in);
//			System.out.println("Enter the values");
			
			ArrayList<Integer> arr = new ArrayList<>(5);
			arr.add(23);
			arr.add(43);
			arr.add(31);
			arr.add(798);
			arr.add(87);
			arr.add(3143);
			arr.add(798);
			arr.add(8787);
			System.out.println(arr);
			 
//			for(int i=0;i<5;i++)
//			{
//				arr.add(sc.nextInt());
//			}
//			
//			for(int i=0;i<5;i++)
//			{
//				System.out.println(arr.get(i));
//			}
			System.out.println(arr.size());
			
			arr.set(4, 8723278);
			arr.remove(4);
			System.out.println(arr.size());
			System.out.println(arr);
			
		}
}
