package com.java.sample;

import java.util.Scanner;

public class ConvoDriver {

	public static void main(String[] args) {
		
		getname();
		
		
	}
	public static void getname()
	{
		System.out.println("Hi....I'm Alan..\nWhat's your name?");
		Scanner sc = new Scanner(System.in);
		String name = sc.next();
		
	}
}
