package com.javaintro;

public class Bank {
	String username;
	int phonenumber;
	int balance;
	static int accnumber;
	{
		accnumber = accnumber + 1;
	}

	public static void main(String[] args) {
		System.out.println("Main method Started");

		Bank g = new Bank();
		g.username = "komali";
		accnumber = 1000;
		g.phonenumber = 944077;
		g.balance = 100;

		System.out.println("object1");
		System.out.println("username:" + g.username);
		System.out.println("accnumber:" + accnumber);
		System.out.println("phonenumber:" + g.phonenumber);
		System.out.println("balance:" + g.balance);

		System.out.println("object2");
		Bank g1 = new Bank();
		g1.username = "sss";
		g1.phonenumber = 944079;
		g1.balance = 1000;

		System.out.println("username:" + g1.username);
		System.out.println("accnumber:" + accnumber);
		System.out.println("phonenumber:" + g1.phonenumber);
		System.out.println("balance:" + g1.balance);

	}

}
