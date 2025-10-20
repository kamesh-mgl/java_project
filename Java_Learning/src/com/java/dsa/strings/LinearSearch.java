package com.java.dsa.strings;

import java.util.Scanner;

public class LinearSearch {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the String:");
		String str = sc.next();
		System.out.println("Enter the target to search:");
		String s = sc.next();
		char ch = s.charAt(0);

//		System.out.println(search1(str, ch));
//		System.out.println(search3(str, ch));
		
		int n = search2(str,ch);
		if(n==-1)
			System.out.println(ch + " not found");
		else
			System.out.println(ch + " found at "+n );
		
		System.out.println(searchRange(str,ch,1,4));

	}
	
	// character present or not returns true or false only
	
	private static boolean search1(String str, char ch) {

		if (str.length() == 0)
			return false;

		for (int i = 0; i < str.length(); i++) {
			if (ch == str.charAt(i))
				return true;
		}
		return false;
	}
	
	//returns the index of the character
	
	private static int search2(String str, char ch) {

		if (str.length() == 0)
			return -1;

		for (int i = 0; i < str.length(); i++) {
			if (ch == str.charAt(i))
				return i;
		}
		return -1;
	}

	//character present or not returns true or false only ---using for each
	
	private static boolean search3(String str, char ch) {

		if (str.length() == 0)
			return false;

		for (char target : str.toCharArray()) {
			if (ch == target)
				return true;
		}
		return false;
	}
	
	public static int searchRange(String str, char target,int start,int end)
	{
		if(str.length()==0)
		return -1;
		
		for(int i = start;i<=end;i++)
		{
			if(target == str.charAt(i))
				return i;
		}
		return -1;
		
	}
}




























