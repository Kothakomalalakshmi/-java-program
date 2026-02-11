package com.javaintro;

public class Methods {
	
	public void h(){
		System.out.println("method1 called");
		i();
	}
	public void i(){
		System.out.println("method2 called");
		j();
	}
	public static void j(){
		System.out.println("method3 called");
		k();
	}
	public static void k(){
		System.out.println("method4 called");
	}

	static {
		Methods a = new Methods(); 
		a.h();
	}
	public static void main(String[] args) {	

	}

}
