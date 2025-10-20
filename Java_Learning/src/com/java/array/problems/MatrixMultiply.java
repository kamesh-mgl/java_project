package com.java.array.problems;

import java.util.Arrays;

public class MatrixMultiply {
	public static void main(String[] args) {

		int[][] a = {   { 1, 2, 3 },
						{ 1, 2, 3 },
						{ 4, 5, 6 } };
		int[][] b = {   { 1, 2, 3 },
					    { 1, 2, 3 },
						{ 4, 5, 6 } };
		int[][] c = new int[a.length][a[0].length];

		for (int i = 0; i < a.length; i++) {
			for (int j = 0; j < a[0].length; j++) {
				for(int k = 0;k<a[0].length;k++){
					c[i][j]+=a[i][k]*b[k][j];
				}
			}
		}

		for (int[] n : c) {
			System.out.println(Arrays.toString(n));
		}
	}

}
