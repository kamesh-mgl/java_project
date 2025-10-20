package com.java.LinkedList;

public class LinkedList {

	private Node first;
	private Node last;
	private int count = 0;
	
	
	public void add(Object e)
	{
		if(first==null)
		{
			first = new Node(e,null);
			count++;
			last = first;
			return;
		}
		
		last.next = new Node(e,null);
		last = last.next;
		count++;
	}
	
	public int size()
	{
		return count;
	}
	
	public Object get(int index)
	{
		if(index<=-1 || index>=size()) throw new IndexOutOfBoundsException();
		
		Node curr = first;
		for(int i = 1;i<size();i++)
		{
			curr = curr.next;
		}
		return curr.ele;
	}
	
}
