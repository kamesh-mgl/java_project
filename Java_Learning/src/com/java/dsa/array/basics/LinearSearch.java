package com.java.dsa.array.basics;

import java.util.Scanner;

public class LinearSearch {
		
	public static void main(String[] args) {
		int[] arr = {21,54,472,12,86,123,87,45,83,1,7,14,8,2,7,58};
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the element:");
		int target = sc.nextInt();
//		System.out.println(indexSearch(arr,target));
		elementSearch2(arr,target);
	}
	
	
//	Q: what is the element in the nth position of the array?
	public static int indexSearch(int[] arr,int target)
	{
		if(arr.length==0)
		{
			System.out.println("no data");
			return -1;
		}
		for(int index = 0;index<arr.length;index++)
		{
			int element = arr[index];
			if(index==target)
				return element;
		}
		System.out.println("out of bound");
		return -1;
	}
	
//	Q: is n is available in the array or not?
	
	public static void elementSearch(int[] arr,int target)
	{
		if(arr.length==0)
			{System.out.println("Element not found");
			return;
			}
		
		
		for(int index = 0;index<arr.length;index++)
		{
			int element = arr[index];
			if(element==target)
			{
				System.out.println("Element is found \nIt is at position "+ index+".");
				return;
			}
		}
		System.out.println("Element not found");
	}
	
//	element search using for each loop
	public static void elementSearch2(int[] arr,int target)
	{
		if(arr.length==0)
			{System.out.println("Element not found");
			return;
			}
		for(int element:arr)
		{
			if(element==target)
			{
				System.out.println("Element is found");	
				return;
			}
		}
		
		System.out.println("Element not found");
		return;
	}
	
}


























