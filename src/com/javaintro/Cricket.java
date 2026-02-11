package com.javaintro;

public class Cricket {
	String cricketername;
	int cricketerid;
	static String countryname;
	static int countryid;
	
	public static void main(String[] args) {
		System.out.println("hello java");
		System.out.println(countryname); //null
		System.out.println(countryid);//0
		
		countryid= 1;
		countryname="India";
		System.out.println("countryname: " + countryname);
		System.out.println("countryid: "+ countryid);

		Cricket g = new Cricket();
		
		System.out.println(g.cricketername);
		System.out.println(g.cricketerid);
		
		g.cricketerid = 18;
		g.cricketername ="Virat Kohli";
		
		System.out.println("cricketername: "+ g.cricketername);//Virat Kohli
		System.out.println("cricketerid:"+ g.cricketerid);//18
		System.out.println("countryname: " + countryname);//India
		System.out.println("countryid: "+ countryid);//1
		
		countryname="Srilanka";
		countryid= 2;
		
		System.out.println("countryname: " + countryname);
		System.out.println("countryid: "+ countryid);

		g.cricketername ="Rohit sharma";
		g.cricketerid =45;
		
		System.out.println("cricketername: "+ g.cricketername);//Rohit sharma
		System.out.println("cricketerid:"+ g.cricketerid);//45
		System.out.println("countryname: " + countryname);//Srilanka
		System.out.println("countryid: "+ countryid);//2
			
		}

	
}
