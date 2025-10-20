package com.java.array.problems;

public class NumbertoWord {

	public static void main(String[] args) {

		int num = 12345678;
		convert(num / 10000000, " Crore ");
		convert((num / 100000) % 100, " Lakhs ");
		convert((num / 1000) % 100, " Thousand ");
		convert((num / 100) % 10, " Hundred and ");
		convert(num % 100,"");
	}

	public static void convert(int n, String s) {
		String[] One = { "", "one", "two", "three", "four", "five", "six", "seven", "eight", "nine", "ten", "eleven",
				"twelve", "thirteen", "fourteen", "fifteen", "sixteen", "seventeen", "eighteen", "nineteen" };

		String[] Two = { "","","twenty", "thirty", "forty", "fifty", "sixty", "seventy", "eighty", "ninety" };
		
		if(n<=19)
		{
			System.out.print(One[n]+"");
		}
		else
			System.out.print(Two[n/10]+" "+One[n%10]+"");
		if(n!=10)
			System.out.print(s);
	}
}
