package com.java.dsa.strings;

public class Palindrome {
		public static void main(String[] args) {
			
			String name = "1234321";
			name = name.toLowerCase();
			
			System.out.println(isPalindrome(name));
		}

		private static boolean isPalindrome(String name) {
			
			if(name==null || name.length()==0)
				return false;
			
			
			for(int i = 0;i<=name.length()/2;i++)
			{
				char start = name.charAt(i);
				char end = name.charAt(name.length()-i-1);
				
				if(start!=end)
				{
					return false;
				}
			}
			
			return true;
		}
}
