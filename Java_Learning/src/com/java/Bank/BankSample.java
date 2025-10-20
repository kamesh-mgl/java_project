	package com.java.Bank;
	
	import java.util.Scanner;
	
	public class BankSample {
	
		public static void main(String[] args) {
	
			System.out.println("Welcome to abc bank..What service do you want?");
			boolean flag = true;
			User user1 = new User();
			while(flag)
			{
				System.out.println(" 1.Create an account\n 2.Get account details\n 3.Deposit money\n 4.Withdraw money\n 5.Exit");
				Scanner sc = new Scanner(System.in);
				System.out.print("Enter your choice:");
				int choice = sc.nextInt();
				
				if (choice == 1) {
					
					user1.accSetter();
				}
				if (choice ==2)
				{
					user1.accGetter();
				}
				if(choice == 3)
				{
					user1.deposit();
				}
				if(choice == 4)
				{
					user1.withdraw();
				}
				if(choice == 5)
				{
					flag = false;
				}
			}
		}
	}
	
	class User {
		private String accName;
		private String accNum;
		private double accBalance;
	
		public void accSetter() {
			Scanner sc = new Scanner(System.in);
			System.out.print("Enter the account holder name:");
			this.accName = sc.nextLine();
			System.out.print("Enter the account number:");
			this.accNum = sc.nextLine();
			System.out.println("Account created");
		}
		public void deposit()
		{
			System.out.println("Enter the amount to deposit:");
			Scanner sc = new Scanner(System.in);
			double cash = sc.nextDouble();
			this.accBalance = this.accBalance + cash ;
			System.out.println("Available balance:"+this.accBalance);
		}
		public void withdraw()
		{
			System.out.println("Enter the amount to withdraw:");
			Scanner sc = new Scanner(System.in);
			double cash = sc.nextDouble();
			this.accBalance = this.accBalance - cash ;
			System.out.println("Available balance:"+this.accBalance);
		}
		public void accGetter()
		{
			System.out.println("Account number:"+this.accNum);
			System.out.println("Account Holder name:"+this.accName);
			System.out.println("Account Balance:"+ this.accBalance);
		}
	}
