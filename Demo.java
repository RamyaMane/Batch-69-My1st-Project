package com.javaintro;

public class Demo {
	static int sid;
	String sname;

//static block
	static {
		System.out.println(23);
	}
//  instance block
	{
		System.out.println("Ramya");
	}

	public static void indhu() {
		float sheight = 5.7f;
		System.out.println(sheight);

	}

	public void Ammu() {
		long smobileno = 8919525058l;
		System.out.println("student mobile no is :"+smobileno);
	}

	public static void main(String[] args) {
		Demo r1 = new Demo();
		indhu();
		r1.Ammu();
	}
}
