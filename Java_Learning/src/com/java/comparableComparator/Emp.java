package com.java.comparableComparator;

public class Emp implements Comparable {

	String name;
	int id;
	double sal;
	static int x = 100;
	
	public Emp (String n, double s)
	{
		name = n;
		sal = s;
		id = x++;
	}
	
	public int compareTo (Object arg)
	{
		Emp e = (Emp)arg;
		return name.compareTo(e.name);
	}
	
	public String toString()
	{
		return "Emp[name = " + name + ", id = " + id + ", sal = "+ sal + "]";
	}
	
}
