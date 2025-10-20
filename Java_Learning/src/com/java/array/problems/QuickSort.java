package com.java.array.problems;

import java.util.Arrays;

public class QuickSort {
	public static void main(String[] args) {
		int[]arr = {9,2,8,3,7,5,1,8,3};
		sort(arr,0,arr.length-1);
		System.out.println(Arrays.toString(arr));
	}
	
	public static void sort(int[] arr,int st,int end)
	{
		if(st>end)
			return;
		int i = st;
		int j = end;
		if(i<j)
		{
			int pivot = (st+end)/2;
			while(arr[i]<arr[pivot])
				i++;
			while(arr[j]>arr[pivot])
				j--;
		}
		if(i<=j)
		{
			int temp = arr[i];
			arr[i] = arr[j];
			arr[j]=temp;
			i++;
			j--;
		}
		sort(arr,st,j);
		sort(arr,i,end);
		
	}
}
