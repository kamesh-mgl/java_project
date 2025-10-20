package com.java.dsa.strings;

import java.util.Arrays;

public class Demo2 {
		public static void main(String[] args) {
			
			System.out.println(Arrays.toString(new int[]{2, 3, 4, 5}));
			
			String name = "kamesh";
			String name1 = new String("kamesh");
			System.out.println(Arrays.toString(name1.toCharArray()));
			System.out.println(name==name1);
			System.out.println(name.equals(name1));
			System.out.println(Arrays.toString(name.toCharArray()));
		}
}
	