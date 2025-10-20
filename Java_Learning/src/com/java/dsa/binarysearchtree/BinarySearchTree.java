package com.java.dsa.binarysearchtree;

import java.util.ArrayDeque;
import java.util.Queue;

public class BinarySearchTree {

	private Node root;
	private int count = 0;
	private boolean flag = true;

	public boolean add(int k) {
		root = add(k, root);
		return flag;
	}

	public Node add(int key, Node n) {
		if (n == null) {
			n = new Node(key);
			count++;
			flag = true;
			return n;
		}
		if (key < n.key)
			n.left = add(key, n.left);
		else if (key > n.key)
			n.right = add(key, n.right);
		else
			flag = false;

		return n;

	}

	public int size() {
		return count;
	}

	public void preOrder() {
		preOrder(root);
	}

	public void postOrder() {
		postOrder(root);
	}

	public void inOrder() {
		inOrder(root);
	}

	public void preOrder(Node n) {
		if (n == null)
			return;
		System.out.println(n.key);
		preOrder(n.left);
		preOrder(n.right);
	}

	public void postOrder(Node n) {
		if (n == null)
			return;

		postOrder(n.left);
		postOrder(n.right);
		System.out.println(n.key);
	}

	public void inOrder(Node n) {
		if (n == null)
			return;

		inOrder(n.left);
		System.out.println(n.key);
		inOrder(n.right);

	}

	public void levelOrder() {
		Queue<Node> q = new ArrayDeque();
		q.add(root);
		while (!q.isEmpty()) {
			Node n = q.poll();
			System.out.print(n.key + " ");
			if (n.left != null)
				q.add(n.left);
			if (n.right != null)
				q.add(n.right);
		}
	}

	public void remove(int key) {
		remove(key, root);
	}

	public Node remove(int key, Node n)
	{
		if(n == null)
		{
			return null;
		}
		if(key<n.key)
		{
			n.left = remove(key,n.left);
		}
		else if(key>n.key)
		{
			n.right = remove(key,n.right);
		}
	else {
		if(n.left== null)
		{
			count--;
			return n.right;
		}
		else if(n.right == null)
		{
			count--;
			return n.left;
		}
		else {
			n.key = minEle(n.right);
			n.right = remove(n.key,n.right);
		}
	}
		return n;
	}
	
	public int minEle(Node n)
	{
		int min = n.key;
		while(n.left!=null)
		{
			min = n.left.key;
			n = n.left;
		}
		return min;
	}
	
}
