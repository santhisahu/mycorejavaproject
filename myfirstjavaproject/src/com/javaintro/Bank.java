package com.javaintro;

public class Bank {

	// instance variables
	long accountNumber;
	String accountHolderName;
	int balance;

	// static variables
	static String branch;
	static String bankName;

	public static void main(String[] args) {
		System.out.println("main method started !");

		// static variable initialization
		branch = "hydrabad";
		bankName = "HDFC Bank";

		// instance variable initialization
		// customer-1
		Bank hdfc = new Bank();
		hdfc.accountNumber = 123456789;
		hdfc.accountHolderName = "santhi";
		hdfc.balance = 1000;
		System.out.println("user1");

		System.out.println(branch);
		System.out.println(bankName);

		System.out.println("accountNumber:" + hdfc.accountNumber);
		System.out.println("HolderName:" + hdfc.accountHolderName);
		System.out.println("balance:" + hdfc.balance);

		// **************************************
		Bank hdfc1 = new Bank();
		hdfc1.accountNumber = 970454478;
		hdfc1.accountHolderName = "jaswanth";
		hdfc1.balance = 5000;
		System.out.println("user2");

		System.out.println(branch);
		System.out.println(bankName);

		System.out.println("accountNumber:" + hdfc1.accountNumber);
		System.out.println("HolderName:" + hdfc1.accountHolderName);
		System.out.println("balance:" + hdfc1.balance);

		//******************************************
		
		Bank hdfc2 = new Bank();
		hdfc2.accountNumber = 98765432;
		hdfc2.accountHolderName = "srinu";
		hdfc2.balance = 10000;
		System.out.println("user3");

		System.out.println(branch);
		System.out.println(bankName);

		System.out.println("accountNumber:" + hdfc2.accountNumber);
		System.out.println("HolderName:" + hdfc2.accountHolderName);
		System.out.println("balance:" + hdfc2.balance);

		System.out.println("main method ended !");


	}

}
