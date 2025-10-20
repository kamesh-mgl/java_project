package com.java.oops.polymorphism;

public class Phone {

	Sim s;
	
	public Phone()
	{
		this.s = new Jio();
	}
	
	public static void main(String[] args) {
		
		Phone p = new Phone();
		p.call();
	}
	
	public void call()
	{
		s.connect();
	}
}

interface Sim
{
	void connect();
}

class Airtel implements Sim
{
	public void connect()
	{
		System.out.println("Airtel connected");
	}
}

class Jio implements Sim
{
	public void connect()
	{
		System.out.println("Jio connected");
	}
}

class Vi implements Sim
{
	public void connect()
	{
		System.out.println("Vi connected");
	}
}
