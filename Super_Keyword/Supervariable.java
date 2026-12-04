package com.tnsif.superkeyword;

class Product{
	String name="Electronic product";
}
class Laptop extends Product{
	String name="Dell Laptop";
	
	void display() {
		System.out.println("child variable:"+name);
		System.out.println("parent variable:"+super.name);
	}
}
public class Supervariable {
	public static void main(String args[]) {
		Laptop l=new Laptop();
		l.display();
	}
}
