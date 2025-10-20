package com.java.oops.objectmethods;

import com.java.oops.polymorphism.Phone;

public class Test1 {
	
	public static void main(String[] args) {
		
		Test1 t = new Test1();
		System.out.println(t);
		Phone p = new Phone();
		p.call();
	}
	
	public String toString()
	{
		String s = "Test1";
		return s;
	}
}
