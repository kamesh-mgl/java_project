package com.java.dsa.strings.stringproblems;

public class RemoveExtraSpaces {

	public static void main(String[] args) {

		m1(" java    is    easy    ");
		m2("java      is       easy");
		
	}
	
	public static void m1(String s)
	{
		s = s.trim();
		char[] ch = s.toCharArray();
		String res = "";

		for (int i = 0; i <s.length(); i++) {
			if(i==0 || i==s.length()-1) {
				res+=ch[i];
				continue;
			}
			if(ch[i]=='\u0000')
			{
				continue;
			}
			else if(ch[i-1]=='\u0000'&& ch[i]==' ')
			{
				ch[i]='\u0000';
				continue;
			}
			
			if (ch[i - 1] == ' ') {
				ch[i]='\u0000';
			} else {
				res += ch[i];
			}
		}
		System.out.println(res);
	}
	
	public static void m2(String s)
	{
		s=s.trim();
		int i =0;
		String res = "";
		while(i<s.length())
		{
			while(i<s.length()&&s.charAt(i)==' ')
				i++;
			while(i<s.length()&&s.charAt(i)!=' ')
			{
				res+=s.charAt(i);
				i++;
			}
			if(i<s.length())
				res+=" ";
		}
		System.out.println(res);
	}
}





























