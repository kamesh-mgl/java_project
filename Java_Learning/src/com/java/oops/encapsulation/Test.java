package com.java.oops.encapsulation;

public class Test {

	private int i;
	private int j;
	
	public Test(int i,int j)
	{
		this.i = i;
		this.j = j;
	}
	
	public int getI()
	{
		return i;
	}
	
	public int getJ()
	{
		return j;
	}
	public void setI(int i)
	{
		this.i = i;
	}
	public void setJ(int j)
	{
		this.j = j;
	}
	public static void main(String[] args) {
		
		Test t  = new Test(10,20);
		System.out.println(t.getI());
		System.out.println(t.getJ());
		t.setI(30);
		t.setJ(50);
		System.out.println(t.getI());
		System.out.println(t.getJ());
	}
}
