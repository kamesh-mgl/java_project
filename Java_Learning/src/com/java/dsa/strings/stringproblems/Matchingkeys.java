package com.java.dsa.strings.stringproblems;

public class Matchingkeys {

	public static void main(String[] args) {
		
		String s = "abadababba";
		String key  = "ab";
		int st = 0;
		int end = 1;
		int count = 0;
		
		while(end<s.length())
		{
			String ss = s.substring(st, end+1);
			System.out.println(ss);
			if(key.equals(ss))
				count++;
			st++;
			end++;
		}
		System.out.println(count);
	}
}
