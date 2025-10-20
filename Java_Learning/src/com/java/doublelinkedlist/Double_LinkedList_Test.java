package com.java.doublelinkedlist;

public class Double_LinkedList_Test {

	public static void main(String[] args) {
		
		DoubleLinkedList l = new DoubleLinkedList();
		
		l.add(10);
		l.add(20);
		l.add(30);
		l.add(40);
		System.out.println(l);
		l.add(0,50);
		System.out.println(l);
		l.add(60);
		System.out.println(l);
		l.remove(0);
		System.out.println(l);
		l.remove(3);
		System.out.println(l);
		System.out.println(l.get(2));
	}
}
