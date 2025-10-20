package com.java.dsa.strings.stringproblems;

public class Unique {
	
	public static void main(String[] args) {
		
		String s = new String("java is easy");
		char[] ch = s.toCharArray();
		String res = "";
		
		for(int i = 0;i<s.length();i++)
		{
			int count = 1;
			if(ch[i]=='\u0000')continue;
			for(int j = i+1;j<s.length();j++)
			{
				if(ch[i] == ch[j])
				{
					count++;
					ch[j]='\u0000';
				}
			}
			if(count==1)
				res+=ch[i];
		}
		System.out.println(res);
		
			
	}
}
