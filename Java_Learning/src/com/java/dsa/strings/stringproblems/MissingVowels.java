package com.java.dsa.strings.stringproblems;

public class MissingVowels {

	public static void main(String[] args) {
		String s1= "AEIOUaeiou";
		String s2 = "aeiou";
		String res = "";
		
		for(int i = 0;i<s1.length();i++)
		{
			char ch = s1.charAt(i);
			if(!s2.contains(ch+""))
				res+=ch;
		}
		System.out.println(res);
	}
	
}
