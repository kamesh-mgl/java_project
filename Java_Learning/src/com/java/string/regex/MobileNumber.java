package com.java.string.regex;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class MobileNumber {

	public static void main(String[] args) {
		
		String exp = "[6789][0-9]{9}";
		String s = "989899898";
		Pattern p = Pattern.compile(exp);
		Matcher m = p.matcher(s);
		if(m.matches())
			System.out.println("valid");
		else
			System.out.println("invalid");
	}
}
