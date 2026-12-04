package com.tnsif.encapsulationdemo;
//demo for encpsulation
class Test {
	private String name;
	private int age;
	
	public void displaydetails(){
		name="rahul";
		age=8;
		
		System.out.println("name:"+name);
		System.out.println("age:"+age);
	}
}
public class Student{
	public static void main(String args[]) {
		Test t=new Test();
		t.displaydetails();
	}
}
