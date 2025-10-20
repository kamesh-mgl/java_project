package com.java.dsa.binarysearchtree;

public class Test1 {

	public static void main(String[] args) {
		
		BinarySearchTree b = new BinarySearchTree();
		
		b.add(50);
		b.add(30);
		b.add(10);
		b.add(40);
		b.add(70);
		b.add(60);
		b.add(90);
		System.out.println(b.add(10));
		System.out.println(b.add(10));
		System.out.println(b.add(10));
		System.out.println(b.add(10));
		System.out.println(b.add(100));
		System.out.println(b.add(20));

		
		//b.preOrder();
		//b.postOrder();
//		b.inOrder();
		
		b.remove(100);
		b.levelOrder();
		
	}
}
