package com.java.dsa.strings.stringproblems;

public class Occurence {
	public static void main(String[] args) {

		occ("rahul");
		occurence("rahul");
	}
	
	//Using without replace method[normal]
	public static void occ(String s)
	{
		char[] ch = s.toCharArray();

		for (int i = 0; i < s.length(); i++) {
			if (ch[i] == '\u0000')
				continue;
			int count = 1;
			for (int j = i + 1; j < s.length(); j++) {
				if (ch[i] == ch[j]) {
					count++;
					ch[j] = '\u0000';
				}
			}
			System.out.println(ch[i] + " = " + count);
		}
	}

	// using replace method [updated version]

	public static void occurence(String s1)
		{
			String s2 = "";
			while(s1.length()>0)
			{
				char ch = s1.charAt(0);
				s2 = s1.replace(ch+"", "");
				System.out.println(ch + " = " + (s1.length()-s2.length()));
				s1=s2;
			}
		}
}
