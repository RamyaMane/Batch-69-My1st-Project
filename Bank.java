package com.javaintro;

public class Bank {
	static Integer accountNumber = 12031;
	String holderName;
	Double balance;
	public  void display() {
		System.out.println("accountNumber"+accountNumber);
		System.out.println("holderName"+holderName);
		System.out.println("balance"+balance);
		accountNumber = accountNumber+1;
		
		

       
		
	}

	public static void main(String[] args) {
		Bank b1 = new Bank();
		b1.holderName = "Ramya";
		b1.balance = 2000.8;
		b1.display();
		
		Bank b2 = new Bank();
		b2.holderName = "Triveni";
		b2.balance = 10000.5;
		b2.display();
		
		Bank b3 = new Bank();
		b3.holderName = "Afrin";
		b3.balance = 50000.5;
		b3.display();

		
        
		
	}

}
