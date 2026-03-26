package com.javaintro;

public class Student {

	String StudentName;
	int StudentRollNumber;
	String StudentEmailid;
	String StudentAddress;

	public static void main(String[] args) {
		System.out.println("main method started !");
		int count = 0;

		Student a1 = new Student();
		a1.StudentName = "santhi";
		a1.StudentRollNumber = 01;
		a1.StudentEmailid = "santhi@gamil.com";
		a1.StudentAddress = "sklm";

		System.out.println("StudentNAme:" + a1.StudentName);
		System.out.println("StudentRollNumber:" + a1.StudentRollNumber);
		System.out.println("StudentEmailid:" + a1.StudentEmailid);
		System.out.println("StudentAddress:" + a1.StudentAddress);

		count++;

		// ************************************************************

		Student a2 = new Student();
		a2.StudentName = "jaswanth";
		a2.StudentRollNumber = 02;
		a2.StudentEmailid = "jasu@gamil.com";
		a2.StudentAddress = "hyd";

		System.out.println("StudentNAme:" + a2.StudentName);
		System.out.println("StudentRollNumber:" + a2.StudentRollNumber);
		System.out.println("StudentEmailid:" + a2.StudentEmailid);
		System.out.println("StudentAddress:" + a2.StudentAddress);

		count++;

		// ************************************************************
		Student s1 = new Student();
		s1.StudentName = "prathyusha";
		s1.StudentRollNumber = 03;
		s1.StudentEmailid = "abcd@gamil.com";
		s1.StudentAddress = "vijaywada";

		System.out.println("StudentNAme:" + s1.StudentName);
		System.out.println("StudentRollNumber:" + s1.StudentRollNumber);
		System.out.println("StudentEmailid:" + s1.StudentEmailid);
		System.out.println("StudentAddress:" + s1.StudentAddress);
		count++;

		// *******************************************************************
		Student s2 = new Student();
		s2.StudentName = "sukanya";
		s2.StudentRollNumber = 04;
		s2.StudentEmailid = "xyz@gamil.com";
		s2.StudentAddress = "vizag";

		System.out.println("StudentNAme:" + s2.StudentName);
		System.out.println("StudentRollNumber:" + s2.StudentRollNumber);
		System.out.println("StudentEmailid:" + s2.StudentEmailid);
		System.out.println("StudentAddress:" + s2.StudentAddress);
		count++;

		// *********************************************************
		Student s3 = new Student();
		s3.StudentName = "srinu";
		s3.StudentRollNumber = 05;
		s3.StudentEmailid = "srinu@gamil.com";
		s3.StudentAddress = "sklm";

		System.out.println("StudentNAme:" + s3.StudentName);
		System.out.println("StudentRollNumber:" + s3.StudentRollNumber);
		System.out.println("StudentEmailid:" + s3.StudentEmailid);
		System.out.println("StudentAddress:" + s3.StudentAddress);
		count++;
		System.out.println("number of objects:" + count);

		System.out.println("main method ended !");

	}

}
