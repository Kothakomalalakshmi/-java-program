package com.javaintro;

public class Studentinfo {
	String Student_name;
	int Student_id;
	int Student_age;
	char Student_gender;
	static int totalsubjects;
	int English;
	int Social;
	int Maths;
	int Science;
	int Hindi;
	int Telugu;
	int Total;
	float Avg;
	

	public static void main(String[] args) {
		Studentinfo s1 =new Studentinfo();
		s1.m();
	}
	
	void m() {
		Student_name="Komali";
		Student_id= 69;
		Student_age=22;
		Student_gender='F';
		totalsubjects=6;
		Telugu=87;
		Hindi=85;
		English=90;
		Maths=92;
		Science=94;
		Social=97;
		Total= Telugu+Hindi+English+Maths+Science+Social;
		Avg= Total/6;
		
		
		System.out.println(Student_name);
		System.out.println(Student_id);
		System.out.println(Student_age);
		System.out.println(Student_gender);
		System.out.println(totalsubjects);
		System.out.println(Telugu);
		System.out.println(Hindi);
		System.out.println(English);
		System.out.println(Maths);
		System.out.println(Science);
		System.out.println(Social);
		System.out.println(Total);
		System.out.println(Avg);
		
	}
	

}
