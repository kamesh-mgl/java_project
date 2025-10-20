package com.java.oops.interfaces;

public class Demo3 {

	public static void main(String[] args) {

		BB b = new BB();
		b.m1();
	}
}

interface C {

	default void m1() {
		System.out.println("C m1()");
	}
}

interface D{

	default void m1() {
		System.out.println("D m1()");	
	}
}

class AA {

	public void m1() {
		System.out.println("AA m1()");
	}
}

class BB extends AA implements C,D{

	public void m1()
	{
		D.super.m1();
	}
}
