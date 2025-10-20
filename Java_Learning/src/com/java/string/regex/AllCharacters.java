package com.java.string.regex;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class AllCharacters {

	public static void main(String[] args) {
		
		String exp = ".?=.*[a-z]";
		String s = "a";
		Pattern p = Pattern.compile(exp);
		Matcher m = p.matcher(s);
		if(m.find())
			System.out.println("valid");
		else
			System.out.println("invalid");
	}
}
