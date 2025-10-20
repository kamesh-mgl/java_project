package com.java.dsa.LinkedListStack;

public class Test {

	public static void main(String[] args) {
		
		LinkedListStack s = new LinkedListStack();
		
		s.push(10);
		s.push(20);
		s.push(30);
		s.push(40);
		s.push(50);
		s.push(60);
		System.out.println(s.peek());
		while(!s.isEmpty())
		{
			System.out.println(s.pop());
		}
		System.out.println(s.isEmpty());
	}
}
