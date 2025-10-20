package com.java.dsa.strings.stringproblems;

public class RemoveDupWords {

	public static void main(String[] args) {
		
		String s = "java is very very easy java";
		String res = "";
		String[] arr = s.split(" ");
		
		for(int i = 0;i<arr.length;i++)
		{
			if(!res.contains(arr[i]))
				res+=arr[i]+" ";
		}
		System.out.println(res.trim());
	}
}
