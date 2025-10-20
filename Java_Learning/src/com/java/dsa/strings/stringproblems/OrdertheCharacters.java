package com.java.dsa.strings.stringproblems;

public class OrdertheCharacters {

	public static void main(String[] args) {
		
		String s = "JspiderS@#123";
		String uc = "",lc = "",nc = "",sp = "";
		
		for(int i = 0;i<s.length();i++)
		{
			char ch = s.charAt(i);
			if(ch>='A' && ch<='Z') uc+=ch;
			else if(ch>='a' && ch<='z') lc+=ch;
			else if(ch>='0' && ch<='9') nc+=ch;
			else sp+=ch;
		}
		System.out.println(nc+sp+lc+uc);
		System.out.println((char)('A'+32));
	}
}
