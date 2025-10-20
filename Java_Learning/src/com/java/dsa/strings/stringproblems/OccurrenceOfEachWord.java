package com.java.dsa.strings.stringproblems;

import java.util.Arrays;

public class OccurrenceOfEachWord {

	public static void main(String[] args) {
		
		String s = "java is very very easy";
		//String[] arr1 = {"","","","",""};
		String[] arr = s.split(" ");
		//System.out.println(Arrays.toString(arr1));
//		int i = 0;
//		int j = 0;
//		int len = s.length();
//		while(i<len)
//		{
//			while(i<len&& s.charAt(i)==' ')
//				i++;
//			while(i<len&& s.charAt(i)!=' ')
//			{
//				arr[j]+=s.charAt(i);
//				i++;
//			}
//			j++;
//			
//		}
		System.out.println(Arrays.toString(arr));
		for(int n = 0;n<arr.length;n++)
		{
			int count = 1;
			if(arr[n].equals(""))continue;
			for(int m=n+1;m<arr.length;m++)
			{
				
				if(arr[n].equals(arr[m]))
				{
					count++;
					arr[m]="";	
				}
			}
			
			System.out.println(arr[n]+" = "+ count);
		}
	}
}
