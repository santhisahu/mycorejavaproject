package com.javaintro;

public class class1 {
	static {
		class1  s1 =  new class1();
     s1.method2();
     method1();
	}
	
	static void method1() {
				
     System.out.println("method1 called");
         	 
     }
		

	void method2() {
	  method3();

	System.out.println("method2 called");
         	 
     }
	void method3() {
		method4();

     System.out.println("method3 called");
		
	void method4() {
	  method5();
		
		System.out.println("method4 called");
		
	}
	void method5() {
		System.out.println("method5 called");
	}


	
 	public static void main(String[] args) {
 		System.out.println("main method started");
 		System.out.println("main method ended");
 		
 		

}
}