package com.javaintro;

public class Testdemo1 {
	static {
		System.out.println("static block");
	}
	{
		System.out.println("Instance block");

	}
	void method2(){
		System.out.println("Instance method2");
	}

	static void method(){
		System.out.println("static method");
		
	}
	 void method1(){
		System.out.println("Instance method1");
	}

	public static void main(String[] args) {
		Testdemo1 g= new Testdemo1();
		g.method2();
		g.method1();
		method();
	}

}
