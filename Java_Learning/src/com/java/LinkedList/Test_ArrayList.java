package com.java.LinkedList;

import java.util.Arrays;

public class Test_ArrayList {

	
	public static void main(String[] args) {
		
		ArrayList<Integer> arr = new ArrayList();
		
		arr.add(10);
		arr.add(30);
		arr.add(20);
		
		arr.add(19,21,1,53,623,745,734);
		
		for(int i = 0;i<arr.size();i++)
		{
			System.out.print(arr.get(i)+", ");
		}
		arr.remove(1);
		System.out.println();
		for(int i = 0;i<arr.size();i++)
		{
			System.out.print(arr.get(i)+", ");
		}
	}
}
