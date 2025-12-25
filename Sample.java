package com.javaintro;

public class Sample {
	 static long sno = 8919525058l;
	char svalue = 'f';
 public static void Ramya() {
	 System.out.println(sno);
	 
 }
 public void indhu() {
	 System.out.println(svalue);
	 Ramya();
 }
	public static void main(String[] args) {
      Sample s1 = new Sample();
      s1.indhu();
	}

}
