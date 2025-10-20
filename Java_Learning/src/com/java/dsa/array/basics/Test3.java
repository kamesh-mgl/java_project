package com.java.dsa.array.basics;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class Test3 {
	 public static void main(String[] args) {
	        int[] arr = {1,2,3,5,6};
	        arr[3] = 4;
	        System.out.println(Arrays.toString(arr));
	        
	        ArrayList<Integer> arr1	 = new ArrayList<>();
	        arr1.add(1);
	        arr1.add(2);
	        arr1.add(0,0);
	        System.out.println(arr1.toString());
	        
	    }
}
