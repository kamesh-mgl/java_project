package com.java.oops.singleton;

public class Theatre {

	static int seats = 200;
	private static Theatre t;
	
	private Theatre()
	{
		
	}
	public static Theatre get()
	{
//		if(t==null)
//		{
//			t = new Theatre();
//			return t;
//		}
		return new Theatre();
	}
	
	public void bookTickets(int n)
	{
		if(n>seats) {
		
			System.out.println(n+" seats not available");
			System.out.println(seats + " seats only available");
			return;
		}
		seats = seats-n;
		System.out.println(n + " seats booked");
		System.out.println(seats + " seats available");
	}
	
	public static void main(String[] args) {
		
		Theatre user1 = Theatre.get();
		Theatre user2 = Theatre.get();
		Theatre user3 = Theatre.get();
		
		user1.bookTickets(10);
		user2.bookTickets(50);
		user3.bookTickets(150);
		user1.bookTickets(100);
		System.out.println(user1);
		System.out.println(user2);

	}
}

















