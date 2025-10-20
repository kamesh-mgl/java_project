package com.java.oops.casting;

abstract public class Car {

	abstract public void start();
	abstract public void accelerate();
	abstract public void stop();
	 void engine()
	{
		System.out.println("Car Petrol Engine");
	}
	 static void tyre()
	 {
		 System.out.println("car tyre()");
	 }
}
class Bmw extends Car
{
	public void start()
	{
		System.out.println("Bmw started");
	}
	public void accelerate()
	{
		System.out.println("Bmw accelerated");
	}
	public void stop()
	{
		System.out.println("Bmw stopped");
	}
	public void airbag()
	{
		System.out.println("Bmw airbag");
	}
	
}

class Benz extends Car
{
	public void start()
	{
		System.out.println("Benz started");
	}
	public void accelerate()
	{
		System.out.println("Benz accelerated");
	}
	public void stop()
	{
		System.out.println("Benz stopped");
	}
	public void gps()
	{
		System.out.println("Benz gps");
	}
	public void engine()
	{
		System.out.println("Benz eletric car");
	}
}
