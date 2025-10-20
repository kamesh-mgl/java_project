package com.java.dsa.strings.stringproblems;

public class VowelCount {

	public static void main(String[] args) {
		
		String s = "javadev";
		String vow = "aeiou";
		int count = 0;
		char[] ch = s.toCharArray();
		
		for(int i = 0;i<s.length();i++)
		{
//			for(int j = 0;j<vow.length();j++)
//			{
//				if(ch[i]==vow.charAt(j))
//				{
//					count++;
//					break;
//				}
			
			if(ch[i]=='a' || ch[i]=='e' || ch[i]=='o' || ch[i]=='i'|| ch[i]=='u')
			{
				count++;
			}
		
			if(count>=3)
				break;
		}
		if(count>=3)
		{
			for(int i = 0;i<s.length();i++)
			{
				if(ch[i]=='_')continue;
				for(int j = 0;j<vow.length();j++)
				{
					if(ch[i]==vow.charAt(j))
						ch[i]='_';
				}
			}
		}
		System.out.println(ch);
	}
}
