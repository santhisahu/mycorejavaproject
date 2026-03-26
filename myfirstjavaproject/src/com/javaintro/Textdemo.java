package com.javaintro;
 
class Student1{

   @Override
   protected void finalize()throws Throwable {
	 System.out.println("finalize method called");
   }
   
}


public class Textdemo {  
	
	

	public static void main(String[] args) {
		System.out.println("main method started!");
		Student1 s1 = new Student1();
		Student1 s2 = new Student1();
		Student1 s3 = new Student1();
		
		
		//nullifying object
        s1=null;
        //reassigning object
        s3=s1;
        //anonymous object
        new Student1();
		
		System.out.println(s1);//null
		System.out.println(s2);//7ad041f3
		System.out.println(s3);//null

	}

}
