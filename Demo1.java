package com.javaintro;

public class Demo1 {
	static int sid = 12345;
	String sname = "virat";
// static block
	static {

		System.out.println(sid);

	}
//    instance block
	{
		System.out.println(sname);
		Demo1 d2 = new Demo1();

	}

	public static void main(String[] args) {
		Demo1 d2 = new Demo1();

	}

}
