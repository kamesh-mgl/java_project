package com.java.doublelinkedlist;

public class Node {

	Object ele;
	Node prev;
	Node next;

	public Node(Object e,Node p,Node n)
	{
		ele = e;
		prev = p;
		next = n;
	}
	public Node(Object e)
	{
		ele = e;
		prev = null;
		next = null;
	}
}
