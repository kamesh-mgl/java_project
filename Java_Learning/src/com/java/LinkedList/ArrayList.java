package com.java.LinkedList;

public class ArrayList<E> {

	private Object[] a = new Object[5];
	private int p = 0;
	
	public void add(E e)
	{
		if(p>=a.length) increaseArraySize();
		a[p++] = e;
	}
	
	public void add(E... elements) {
	    for (E e : elements) {
	        if (p >= a.length) increaseArraySize();
	        a[p++] = e;
	    }
	}

	
	public void increaseArraySize()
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
	
	public void add(int index,E e)
	{
		if(p>=a.length) increaseArraySize();
		for(int i = size()-1;i>=index;i--)
		{
			a[i+1] = a[i];
		}
		a[index] = e;
		p++;
	}
	
	public E get (int index)
	{
		if(index<=-1 || index>=size()) throw new IndexOutOfBoundsException();
		return (E) a[index];
	}
	
	public void remove(int index)
	{
		if(index<=-1 || index>=size()) throw new IndexOutOfBoundsException();
		
		for(int i = index+1;i<size();i++)
		{
			a[i-1] = a[i];
		}
		a[--p] = null;
	}
}


















