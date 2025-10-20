package com.java.oops.basics;

public class Demo1 {
		public static void main(String[] args) {
			
			A a = new A(10,20);
			System.out.println(a.i);
			System.out.println(a.j);
		}
}

class A
{
	int i;
	int j; 
	A(int i)
	{	
		this.i = i;
	}
	A(int i,int j)
	{
		this(i);
		this.j = j;
	}
}
