package com.java.dsa.strings.stringproblems;

public class SecondConsecutive {

	public static void main(String[] args) {
		
		String s = "bosssssssssssssssss";
		char[] ch = s.toCharArray();
		
		for(int i = 0;i<s.length();i++)
		{
			if(i==0)continue;
			if(ch[i]==ch[i-1])
				ch[i] = '$';
		}
		System.out.println(ch);
	}
}
