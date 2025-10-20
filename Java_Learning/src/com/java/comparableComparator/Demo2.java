package com.java.comparableComparator;

import java.util.Arrays;

public class Demo2 {

	public static void main(String[] args) {
		
		Emp[] a = {new Emp("manju", 30000), new Emp("ajju",20000)};
		Arrays.sort(a);
		for(Emp c: a)
		{
			System.out.println(c);
		}
		Arrays.sort(a,new Salcomp());
		for(Emp c: a)
		{
			System.out.println(c);
		}
	}
}
