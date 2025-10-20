package com.java.dsa.searching;

public class BinarySearch {

	public static void main(String[] args) {

		int[] arr = { -43, -32, -17, 0, 2, 5, 7, 9, 12, 13, 19, 25, 47, 65, 84, 98 };
		int target = -43;
		int ans=search(arr,target);
		System.out.println(ans);
	}

	public static int search(int[] arr, int target) {

		int start = 0;
		int end = arr.length - 1;

		while (start <= end) {
			
			int mid = start + ((end-start)/2);
			
			
			if (target == arr[mid]) {
				return mid;
			}
			 else if (target > arr[mid]) {
				start = mid + 1;
			} else {
				end = mid - 1;
			}

		}
		return -1;
	}
}
