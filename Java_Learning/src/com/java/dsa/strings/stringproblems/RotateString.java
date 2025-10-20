package com.java.dsa.strings.stringproblems;

public class RotateString {

	public static void main(String[] args) {
		
		String s= "abcdef";
		String res = s;
		int n = 5;
		
		for(int i = s.length()-1;i>=s.length()-n;i--)
		{
			res = s.charAt(i)+res;
		}
		res = res.substring(0,s.length());
		System.out.println(res);
	}
}
/*
public class StringRotation {
    // Rotate string to the left
    public static String leftRotate(String str, int d) {
        int len = str.length();
        d = d % len; // to handle rotation greater than length
        return str.substring(d) + str.substring(0, d);
    }

    // Rotate string to the right
    public static String rightRotate(String str, int d) {
        int len = str.length();
        d = d % len;
        return str.substring(len - d) + str.substring(0, len - d);
    }

    public static void main(String[] args) {
        String s = "rotation";

        System.out.println("Original: " + s);

        // Left rotate by 2
        String left = leftRotate(s, 2);
        System.out.println("Left Rotate by 2: " + left);

        // Right rotate by 2
        String right = rightRotate(s, 2);
        System.out.println("Right Rotate by 2: " + right);
    }
}
*/
