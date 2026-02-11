package com.javaintro;

public class Bank1 {
	String username;
	int phnnum;
	int balance;
	int accnumber;
	static int sequence;
	{
		sequence=sequence+1;
	}
	
	public static void main(String[] args) {
		System.out.println("Main method");
		
		Bank1 t= new Bank1();
		t.username="komali";
		t.phnnum=12345;
		t.accnumber=1200;
		sequence=543210;
		
		System.out.println("username:"+t.username);
		System.out.println("accnumber:"+t.accnumber);
		System.out.println("phnnum:"+t.phnnum);
		System.out.println("balance:"+t.balance);
		System.out.println("sequence:"+sequence);
		
		System.out.println("**********");

		Bank1 t1= new Bank1();
		t1.username="komali";
		t1.phnnum=123425;
		t1.accnumber=2000;
		
		System.out.println("username:"+t1.username);
		System.out.println("accnumber:"+t1.accnumber);
		System.out.println("phnnum:"+t1.phnnum);
		System.out.println("balance:"+t1.balance);
		System.out.println("sequence:"+sequence);
	}

}
