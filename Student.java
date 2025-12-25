package com.javaintro;

public class Student {
	int sid;
	String sname;
	long smobileno;

	public void display() {
		System.out.println("student id is:" + sid);
		System.out.println("student name is:" + sname);
		System.out.println("student mobileno is:" + smobileno);
	}

	public static void ramya() {
		Student t1 = new Student();
		t1.sid = 10;
		t1.sname = "Hanuman";
		t1.smobileno = 8919525058l;
		t1.display();

	}

	public static void main(String[] args) {
		ramya();
	}

}

