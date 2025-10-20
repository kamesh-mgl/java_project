package com.java.oops.casting;

public class Super {

	public static void main(String[] args) {
		
		A a = new B();
		a.m2();
		B b = (B)a;
		b.m2();
	}
}

class A
{
	static int i = 10;
	int j = 20;
	
	public static void m2()
	{
		System.out.println("A class m2");
	}
	
}
class B extends A
{
	static int i = 30;
	static int j = 40;
	
	public void m1()
	{
		System.out.println(i+" "+j);
		System.out.println(super.i +" "+super.j);
	}
	
	public void m3()
	{
		super.m2();
		System.out.println("B class m2");
	}
}
