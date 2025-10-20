package com.java.oops.casting;

public class Demo1 {
	
	

	public static void main(String[] args) {
		
		Animal a = new Babydog();
		a.bark();
		
	}
}

class Animal
{

	public void bark()
	{
		System.out.println("Animal bark()");
	}

}

class Dog extends Animal{
	
	public void bark() {
		System.out.println("dog bark()");
	}
}

class Babydog extends Dog
{
	public void bark()
	{
		System.out.println("Animal bark()");
	}
	
}
