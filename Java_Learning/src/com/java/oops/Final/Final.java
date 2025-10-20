package com.java.oops.Final;
class Emp
{
	final int id;
	private static int x = 100;
	{
		id = x;
		x++;
	}
	
	final public static void m1()
	{
		System.out.println("Emp m1()");
	}
}
class Employee extends Emp
{
	
}

class Final{
	public static void main(String[] args) {
		
		Emp e1 = new Emp();
		System.out.println(e1.id);
		Emp e2 = new Emp();
		System.out.println(e2.id);
		Emp e3 = new Employee();
		e3.m1();
	}
}
