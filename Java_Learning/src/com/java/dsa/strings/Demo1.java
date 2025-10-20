package com.java.dsa.strings;

import java.util.Arrays;

public class Demo1 {
		public static void main(String[] args) {
			
			String name = "luffy";
			String name1 = "luffy";
			System.out.println(name==name1);
			System.out.println(name.equals(name1));
			
			String name2 = new String("Zoro");
			String name3 = new String("Zoro");
			
			System.out.println(name2==name3);
			System.out.println(name2.equals(name3));
			
			
			//.equals() used to check the values is same or not.
			// == used to check if both the object is same or not
			
			String str = "kamesh";
			char[] arr = str.toCharArray();
			int[] arr1 = {1,2,3,4,5};
			System.out.println(Arrays.toString(arr1));
			
		}
}
