package com.javaintro;

import java.math.*;

public class Queen {
	String Employeename = "King";
	BigDecimal basicSalary = new BigDecimal("5000");
	BigDecimal Pf;
	BigDecimal Da;
	BigDecimal GST;
	BigDecimal monthlySalary;
	BigDecimal annualSalary;

//	instance block
	{
//	 calculations
// for example 
//		for Pf value is 3 
//		3/100 = 0.03 
//		0.03 * 5000 = 150
		Pf = basicSalary.multiply(new BigDecimal("0.03"));
		Da = basicSalary.multiply(new BigDecimal("0.05"));
		GST = basicSalary.multiply(new BigDecimal("0.09"));
		monthlySalary = basicSalary.add(Da).subtract(Pf).subtract(GST);
		annualSalary = monthlySalary.multiply(new BigDecimal("12"));

		System.out.println("Salary Details");
		System.out.println("-----------------------------");
		System.out.println("Employee Name:" + Employeename);
		System.out.println("BasicSalary:" + basicSalary);
		System.out.println("DA(0.05):" + Da);
		System.out.println("PF(0.03) Deduction:" + Pf);
		System.out.println("Gst(0.09) Deduction:" + GST);
		System.out.println("Monthly salary:" + monthlySalary);
		System.out.println("Annual salary:" + annualSalary);

	}

	public static void main(String[] args) {
		Queen q = new Queen();
	}

}
