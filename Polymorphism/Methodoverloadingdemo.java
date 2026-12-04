package com.tnsif.polymorphism;

class Calculator{
	int add(int a, int b) {
		return a+b;
	}
	int add(int a,int b,int c) {
		return a+b+c;
	}
	double add(double a,double b) {
		return a+b;
	}
}

public class Methodoverloadingdemo {
	public static void main(String args[]) {
		Calculator c=new Calculator();
		System.out.println("add 1:"+c.add(1, 4));
		System.out.println("add 2:"+c.add(2,5,6));
		System.out.println("add 3:"+c.add(3.5,6.7));
		
	}
}
