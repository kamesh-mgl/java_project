package com.java.oops.encapsulation;

import java.util.Scanner;

public class A {

	private String username;
	private String password;
	
	public A(String u,String p)
	{
		username = u;
		password = p;
	}
	
	public void changePassword()
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the username:");
		String s1 = sc.next();
		System.out.println("Enter the current password:");
		String s2 = sc.next();
		if(s2.equals(this.password) && s1.equals(this.username))
		{
			System.out.println("Enter the new password:");
			this.password = sc.next();
			System.out.println("Password updated");
		}
		else
		{
			System.out.println("Invalid credentials");
		}
	}
	
	public static void main(String[] args) {
		
		A a = new A("kamesh","kamesh1574");
		a.changePassword();
		a.getPass();
				
	}
	
	public void getPass()
	{
		System.out.println(this.password);
	}
}