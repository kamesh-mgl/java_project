package com.java.dsa.strings.stringproblems;

public class Leet1 {

	public static void main(String[] args) {
		System.out.println(longestPalindrome("afsgargWRR23RWRGSRG"));
	}

	public static String longestPalindrome(String s) {
		String maxstring = "";
		for (int i = 0; i < s.length(); i++) {
			for (int j = i + 1; j <= s.length(); j++) {
				String ss = s.substring(i, j);
				
			}
		}
		return maxstring;
	}

	public static boolean isPali(String s) {
		int st = 0;
		int end = s.length()-1;
		while (st < end) {
			if (s.charAt(st) != s.charAt(end))
				return false;
			st++;
			end--;
		}
		return true;
	}
	
}
