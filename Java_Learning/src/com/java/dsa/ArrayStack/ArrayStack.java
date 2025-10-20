package com.java.dsa.ArrayStack;

public class ArrayStack {

	private Object[] a = new Object[5];
	private int p = 0;
	
	public void push(Object e)
	{
		if(p>=a.length) increaseSize();
		a[p++] = e;
	}
	
	private void increaseSize()
	{
		Object[] temp = new Object[a.length+3];
		for(int i = 0;i<a.length;i++)
		{
			temp[i] = a[i];
		}
		a = temp;
	}
	
	public int size()
	{
		return p;
	}
	
	public boolean isEmpty()
	{
		return p==0;
	}
	
	public Object peek()
	{
		if(isEmpty()) return null;
		return a[p-1];
	}
	
	public Object pop()
	{
		if(isEmpty()) return null;
		
		Object e = a[--p];
		a[p] = null;
		return e;
	}
}
