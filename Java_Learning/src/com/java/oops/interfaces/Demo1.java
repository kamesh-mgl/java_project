package com.java.oops.interfaces;

public class Demo1 {

	public static void main(String[] args) {
		
		I1 i = new A();
		A a = (A)i;
		a.m2();
	}
}

interface I1
{
	static int i = 10;
	void m1();
}
interface I2 extends I1
{
	void m2();
}

class A implements I2 {
	int i = 30;
	
	public void m1()
	{
		System.out.println("A m1()");
	}
	public void m2()
	{
		System.out.println("A m2()");
	}
}

class B implements I2{
	 int i = 20;
	public void m1()
	{
		System.out.println("B m1()");
	}
	public void m2()
	{
		System.out.println("B m2()");
	}
}
