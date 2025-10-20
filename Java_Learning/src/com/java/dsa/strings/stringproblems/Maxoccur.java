package com.java.dsa.strings.stringproblems;

public class Maxoccur {

	public static void main(String[] args) {

		// minOccur("jaaaavaaaadddddeeeeeevvvvvvv");
		maxOccur("jjjaaavvvvvvv");
	}

	// Max occurred character
	public static void maxOccur(String s1) {
		String s2 = "";
		char maxChar = ' ';
		int maxCount = 0;
		int maxcount2 = 0;
		char maxchar2 = ' ';

		while (s1.length() > 0) {
			char ch = s1.charAt(0);

			s2 = s1.replace(ch + "", "");
			int count = s1.length() - s2.length();
			System.out.println(ch + " = " + count);
			if (count > maxCount) {
				maxcount2 = maxCount;
				maxchar2 = maxChar;
				maxChar = ch;
				maxCount = count;
			}
			s1 = s2;
		}
		System.out.println(maxChar + " = " + maxCount);
		System.out.println(maxchar2 + " = " + maxcount2);
	}

	// Min occurred character
	public static void minOccur(String s1) {
		String s2 = "";
		char minChar = ' ';
		int minCount = s1.length();

		while (s1.length() > 0) {
			char ch = s1.charAt(0);

			s2 = s1.replace(ch + "", "");
			int count = s1.length() - s2.length();
			System.out.println(ch + " = " + count);
			if (count < minCount) {
				minChar = ch;
				minCount = count;
			}

			s1 = s2;
		}
		System.out.println("---------------------------------");
		System.out.println(minChar + " = " + minCount);
	}

	// Second min occurred character in a string
	public static void min2nd(String s1) {
		String s2 = "";
		char minChar = ' ';
		int minCount = s1.length();
		String s = "";

		while (s1.length() > 0) {
			char ch = s1.charAt(0);

			s2 = s1.replace(ch + "", "");
			int count = s1.length() - s2.length();
			System.out.println(ch + " = " + count);
			if (count < minCount) {
				minChar = ch;
				minCount = count;
			}
			s+=count;
			s1 = s2;
		}
		System.out.println("---------------------------------");
		System.out.println(minChar + " = " + minCount);
	}

}
