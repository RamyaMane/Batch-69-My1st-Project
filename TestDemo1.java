package com.javaintro;

import java.math.*;

public class TestDemo1 {

	Byte b1 = 1;
	Short s1 = 5;
	Integer i1 = 100;
	Long l1 = 8919525058l;
	Float f1 = 5.7f;
	Double d1 = 100000.00;
	Character c1 = 'f';
	Boolean boo1 = true;
	BigInteger bi1;
	BigInteger bi2;
	BigDecimal bd1;
	CustardApple CA;

	class CustardApple {

	}

	public static void main(String[] args) {
		System.out.println("Main Method Started");
		TestDemo1 t1 = new TestDemo1();
		System.out.println(t1.b1);
		System.out.println(t1.s1);
		System.out.println(t1.i1);
		System.out.println(t1.l1);
		System.out.println(t1.f1);
		System.out.println(t1.d1);
		System.out.println(t1.c1);
		System.out.println(t1.boo1);
//for BigInteger
		BigInteger v = new BigInteger("29881262176571");
		BigInteger q = new BigInteger("1733187939199");
		System.out.println(v);
		System.out.println(q);
		System.out.println(v.add(q));
		System.out.println(v.subtract(q));
		System.out.println(v.multiply(q));
		System.out.println(v.divide(q));
		System.out.println(v.mod(q));

//for BigDecimal		
		BigDecimal r = new BigDecimal("400");
		BigDecimal s = new BigDecimal("200");
		System.out.println(r);
		System.out.println(s);
		System.out.println(r.add(s));
		System.out.println(r.subtract(s));
		System.out.println(r.multiply(s));
		System.out.println("*********division");
		System.out.println(r.divide(s));
		
//		Auto-unboxing
		//int t=757656666564;
		Integer a=213432423;
		int b=a;
		System.out.println(b);
		
		//Auto-Boxing
		System.out.println(a);
		
	int g=a;
	System.out.println(g); 

	}

}
