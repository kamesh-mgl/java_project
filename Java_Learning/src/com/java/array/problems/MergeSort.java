package com.java.array.problems;

import java.util.Arrays;

public class MergeSort {

	public static void main(String[] args) {
		int[] arr = {9,1,7,3,4,6,2};
		sort(arr);
		System.out.println(Arrays.toString(arr));
	}
	
	public static void sort(int[] arr)
	{
		if(arr.length==1) return;
		int[] left = new int[arr.length/2];
		int[] right = new int[arr.length-left.length];
		
		for(int i = 0;i<left.length;i++)
		{
			left[i] = arr[i];
		}
		for(int j = 0;j<right.length;j++)
		{
			right[j] = arr[j+left.length];
		}
		sort(left);
		sort(right);
		merge(left,right,arr);
	}
	
	public static void merge(int[] a,int[] b,int[] arr)
	{
		int i = 0,j = 0,k = 0;
		
		while(i<a.length && j<b.length)
		{
			if(a[i]<b[j])
			{
				arr[k] = a[i];
				i++;
				k++;
			}
			else
			{
				arr[k] = b[j];
				j++;
				k++;
			}
		}
		
		while(i<a.length)
		{
			arr[k] = a[i];
			i++;
			k++;
		}
		while(j<b.length)
		{
			arr[k] = b[j];
			j++;
			k++;
		}
	}
}


























