package com.java.comparableComparator;

public class Circle implements Comparable {

	int radius;
	public Circle(int r)
	{
		radius = r;
	}
	public int compareTo(Object arg)
	{
		Circle n =(Circle)arg;
		return radius-n.radius;
	}
	public String toString()
	{
		return "Circle[radius = "+radius+"]";
	}
}
