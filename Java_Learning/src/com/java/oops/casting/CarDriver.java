package com.java.oops.casting;

import java.util.Scanner;

public class CarDriver {

	public static void main(String[] args) {
		
		drive(getcar());
	}
	public static void drive(Car c)
	{
		c.start();
		c.accelerate();
		c.stop();
		c.engine();
		c.tyre();
		if(c instanceof Bmw) ((Bmw)c).airbag();
		else if(c instanceof Benz) ((Benz)c).gps();
	}
	
	public static Car getcar()
	{
		System.out.println("Choose the Car ");
		System.out.println("1.Bmw \n 2.Benz");
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		
		if(n==1)
			return new Bmw();
		else if(n==2)
			return new Benz();
		else {
			System.out.println("invalid input");
			return getcar();
			}
		}
}
