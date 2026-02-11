package com.javaintro;

public class Student {
	
	static String clgname;
	static int clgid;
	
	String studentname;
	int studentid;
	
	public static void main(String[] args) {
		
		System.out.println(clgname);//null
		System.out.println(clgid);//0
		
		Student a = new Student();
		
		System.out.println(a.studentname);//null
		System.out.println(a.studentid);//0
		
		a.studentid= 69;
		a.studentname="Komali";
		
		System.out.println(a.studentname);//Komali
		System.out.println(a.studentid);//69
				
		clgname="ASIST";
		clgid=12345;
		
		System.out.println(clgname);//ASIST
		System.out.println(clgid);//12345
		System.out.println(a.studentname);//Komali
		System.out.println(a.studentid);//69
	}

}
