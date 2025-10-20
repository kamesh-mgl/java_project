package com.java.dsa.strings.stringproblems;

public class Anagram {

	public static void main(String[] args) {
		
		System.out.println(isAnagram2("keep","peek"));
	}
	
	public static boolean isAnagram1(String s1,String s2)
	{
		while(true)
		{
			if(s1.length()!=s2.length())
			{
				return false;
			}
			if(s1.length()==0 && s2.length()==0)
			{
				return true;
			}
				
			char ch = s1.charAt(0);
			s1 = s1.replace(ch+"", "");
			s2 = s2.replace(ch+"", "");
		}
		
	}
	
	public static boolean isAnagram2(String s1,String s2)
	{
			if(s1.length()!=s2.length())
			{
				return false;
			}
			if(s1.length()==0 && s2.length()==0)
			{
				return true;
			}
				
			char ch = s1.charAt(0);
			s1 = s1.replace(ch+"", "");
			s2 = s2.replace(ch+"", "");
		
		return isAnagram2(s1,s2);
	}
}
