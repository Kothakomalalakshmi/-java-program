package com.javaintro;

public class Objcount {
	static int count = 0;
	{

		count++;  //count=count+1
	}

	public static void main(String[] args) {
		Objcount g = new Objcount();
		Objcount g1 = new Objcount();
		Objcount g2 = new Objcount();
		Objcount g3 = new Objcount();

		System.out.println("Object count: " + count);

	}
}
