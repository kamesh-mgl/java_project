package com.java.string.regex;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class EmailValidation {

	public static void main(String[] args) {
		
		String exp = "[a-z][a-z0-9]+@[ge]mail[.]com";
		String s = "fhg5555334vvjoitoi5fhg@email.com";
		Pattern p = Pattern.compile(exp);
		Matcher m = p.matcher(s);
		if(m.matches())
			System.out.println("valid");
		else
			System.out.println("invalid");
	}
}
