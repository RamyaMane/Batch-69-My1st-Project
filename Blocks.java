package com.javaintro;

public class Blocks {

//	static block 1
	static {
		System.out.println("static block 1 executed");
	}

//	static block 2
	static {
		System.out.println("static block 2 executed");
	}

//	instance block
	{
		System.out.println("instance block executed");

	}

	public Blocks() {
		System.out.println("constructor executed");
	}

	public static void main(String[] args) {
		System.out.println("main method executed");
		Blocks b1 = new Blocks();

	}

}
