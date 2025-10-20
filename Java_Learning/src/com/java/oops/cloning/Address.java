package com.java.oops.cloning;

public class Address {

	String city;
	String Country;

	public Address(String city, String country) {
		this.city = city;
		this.Country = country;
	}

	public String toString() {
		return "Address (city = " + city + ", country = " + Country + ")";
	}

	public static void main(String[] args) {

		Address a = new Address("Bangalore", "india");
		System.out.println(a);
	}
}
