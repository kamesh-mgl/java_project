package com.java.dsa.strings.stringproblems;

public class WordCount {

	public static void main(String[] args) {

		String s = "java          very very easy";

		int count = 0;

		int i = 0;
		while (i < s.length()) {
			if (s.charAt(i) == ' ' && s.charAt(i - 1) == ' ') {
				i++;
				continue;
			}
			while (i < s.length() && s.charAt(i) != ' ')
				i++;
			count++;
			i++;
		}
		System.out.println(count);
	}

}