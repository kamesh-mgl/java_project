package com.java.doublelinkedlist;

public class DoubleLinkedList {

	private Node first;
	private Node last;
	private int count = 0;
	
	public void add (Object e)
	{
		if(first==null)
		{
			first = new Node(e);
			last = first;
			count++;
			return;
		}
		
		last.next = new Node(e,last,null);
		last = last.next;
		count++;
	}
	
	public void add(int index,Object e)
	{
		if(index<=-1 || index>=size())
		{
			throw new IndexOutOfBoundsException();
		}
		if(index==0)
		{
			 Node n = new Node(e,null,first);
			 first.prev = n;
			 first = n;
			 count++;
			 return;
		}
		Node curr = first;
		for(int i = 1;i<index;i++)
		{
			curr = curr.next;
		}
		
		Node n= new Node(e,curr,curr.next);
		curr.next.prev = n;
		curr.next = n;
		count++;
	}
	
	public void remove(int index)
	{
		if(index<=-1 || index>=size())
		{
			throw new IndexOutOfBoundsException();
		}
		
		if(index==0)
		{
			first = first.next;
			if(first!=null)
				first.prev = null;
			else
				last = null;
			count--;
		}
		Node curr = first;
		for(int i = 1; i<index;i++)
			curr = curr.next;
		curr.next = curr.next.next;
		if(curr.next!=null)
			curr.next.prev = curr;
		else
			last = curr;
		count--;
	}
	
	public Object get(int index)
	{
		if(index<=-1 || index>=size())
		{
			throw new IndexOutOfBoundsException();
		}
		Node curr = first;
		for(int i = 1;i<=index;i++)
			curr = curr.next;
		return curr.ele;
	}
	public void reverse()
	{
		Node temp = first;
		first = last;
		Node curr = last;
		while(curr!=null)
		{
			Node temp1 = curr.prev;
			curr.prev = curr.next;
			curr.next = temp1;
			curr = curr.next;
		}
		
		last = temp ;
	}
	public int size()
	{
		return count;
	}
	@Override
	public String toString()
	{
		String s = "[" + first.ele;
		Node curr = first;
		while(curr.next!=null)
		{
			curr = curr.next;
			s = s+","+curr.ele;
		}
		s = s+ "]";
		return s;
	}
}
























