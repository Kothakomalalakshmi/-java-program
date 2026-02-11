package com.javaintro;

public class Testdemo2 {
	int useramt;
	static int pencil;

	public static void main(String[] args) {
		Testdemo2 t=new Testdemo2();
		
		t.useramt=100;
		pencil=7;
		
		System.out.println(t.useramt/pencil);//divide
		System.out.println(t.useramt%pencil);//remainder
		

	}

}
