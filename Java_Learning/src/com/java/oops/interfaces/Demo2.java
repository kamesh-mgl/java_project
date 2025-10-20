package com.java.oops.interfaces;

public class Demo2 {
	public static void main(String[] args) {
		
		System.out.println("demo2 main()");
		Switch i  = new Fan();
		((Fan)i).increaseSpeed();
	}
	
}

interface Switch
{
	void onSwitch();
	void offSwitch();
}

interface Regulator{
	void increaseSpeed();
	void decreaseSpeed();
}

class Fan implements Switch,Regulator
{
	@Override
	public void onSwitch()
	{
		System.out.println("Fan is on");
	}

	@Override
	public void increaseSpeed() {
		
		System.out.println("Speed Increased");
	}

	@Override
	public void decreaseSpeed() {
		
		System.out.println("Speed Decreased");
	}

	@Override
	public void offSwitch() {
		
		System.out.println("Fan is off");
	}
}