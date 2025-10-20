package com.java.dsa.strings.stringproblems;

public class MatchingSubstring {

	public static void main(String[] args) {

		System.out.println(match("sadbutsad","sad"));
		System.out.println(match("tcoleede","lee"));
	}
	public static int match(String s1,String s2)
	{
		int j = s2.length();
		
		for (int i = 0; i < s1.length(); i++) {
			if(j>s1.length()) return -1;
			if (s2.equals(s1.substring(i, j))) {
				return i;
			}
			j++;
		}
		return -1;
	}
}
