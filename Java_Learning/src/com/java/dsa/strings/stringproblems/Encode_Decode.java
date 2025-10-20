package com.java.dsa.strings.stringproblems;

import java.util.Scanner;

public class Encode_Decode {

	public static void main(String[] args) {
		
		Scanner s = new Scanner(System.in);
		int n = 0;
		while(n<10)
		{
			System.out.println("Enter a string:");
			String s1 = s.nextLine();
			String res = encode(s1,10);
			System.out.println(res);
			System.out.println(decode(res,10));
			n++;
		}
		
	}
	public static String encode(String s,int n)
	{
		char[] ch = s.toCharArray();
		for(int i = 0;i<ch.length;i++)
		{
			if(Character.isUpperCase(ch[i]))
			{
				ch[i] = (char)(((((ch[i]+n-'A')%26)+26)%26)+'A');
			}
			else if(Character.isLowerCase(ch[i]))
			{
				ch[i] = (char)(((((ch[i]+n-'a')%26)+26)%26)+'a');
			}
		}
		return new String(ch);
	}
	public static String decode(String s , int n)
	{
		return encode(s,-n);
	}
}
