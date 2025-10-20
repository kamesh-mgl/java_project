package com.java.oops.basics;

public class Demo2 {

	public static void main(String[] args) {
		
		Onepiece n = new Onepiece("Luffy","StrawHats","Nika",300000);
		System.out.println(n);
		Onepiece m = new Onepiece("Zoro","StrawHats","ThreeSwordStyle",200000);
		System.out.println(m);
	}
}

class Onepiece
{
	String name;
	String team;
	String power;
	double bounty;
	
	Onepiece(String n,String t,String p,double b)
	{
		name = n;
		this.team = t;
		this.power = p;
		bounty = b;
	}
}
