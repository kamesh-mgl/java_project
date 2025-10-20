package com.java.dsa.strings.stringproblems;

public class SubString {

	public static void main(String[] args) {
		
		String s = "malayalam";
		
		substrings(s);
		System.out.println("--------------------------------");
		System.out.println(bigPali(s));
		System.out.println("--------------------------------");
		System.out.println(smallPali(s));
		
		
	}
	
	public static void substrings(String s)
	{
		for(int i = 1;i<s.length();i++)
		{
			for(int j = i+3;j<s.length();j++)
			{
				System.out.println(s.substring(i,j));
			}
		}
	}
	
	public static boolean isPali(String s)
	{
		int i = 0;
		int j = s.length()-1;
		while(i<j)
		{
			if(s.charAt(i)!=s.charAt(j))
				return false;
			i++;
			j--;
		}
		return true;
	}
	public static String bigPali(String s)
	{
		String bigpali = "";
		for(int i = 1;i<s.length();i++)
		{
			for(int j = i+3;j<s.length();j++)
			{
				String str = s.substring(i,j);
				if(isPali(str))
				{if(str.length() > bigpali.length())
					bigpali = str;
				}
			}
		}
		return bigpali;
	}
	
	public static String smallPali(String s)
	{
		String smallpali = s;
		for(int i = 1;i<s.length();i++)
		{
			for(int j = i+3;j<s.length();j++)
			{
				String str = s.substring(i,j);
				if(isPali(str))
				{if(str.length() < smallpali.length())
					smallpali = str;
				}
			}
		}
		return smallpali;
	}
	

}
