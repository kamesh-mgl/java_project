package com.java.dsa.LinkedListStack;

import java.util.EmptyStackException;

public class LinkedListStack {

	private Node first = null;
	private int count = 0;

	public void push(Object e) {
		if (first == null) {
			first = new Node(e);
			count++;
			return;
		}

		Node n = new Node(e);
		n.next = first;
		first = n;
		count++;
	}

	public Object pop() {
		if (isEmpty())
			throw new EmptyStackException();

		Object e = first.ele;
		first = first.next;
		count--;
		return e;
	}

	public Object peek() {
		if (isEmpty())
			throw new EmptyStackException();

		return first.ele;
	}

	public boolean isEmpty() {
		return count == 0;
	}

	public int size() {
		return count;
	}
}
