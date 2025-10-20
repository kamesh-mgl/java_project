package com.java.comparableComparator;

import java.util.Arrays;
import java.util.Comparator;

public class Test1 {

	public static void main(String[] args) {
		
		String[] a = {"Javascript","c++","C","Java","Python"};
		Arrays.sort(a,new Lencomp());
		
		for(String s: a)
		{
			System.out.println(s);
		}
		
	}
}

class Lencomp implements Comparator
{
	public int compare (Object arg1,Object arg2)
	{
		return ((String)arg1).length()-((String)arg2).length();
	}
}
