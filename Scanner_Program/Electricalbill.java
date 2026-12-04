package com.tsif.scannerprogram;

import java.util.Scanner;

public class Electricalbill {
	public static void main(String args[]) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter customer name:");
		String name=sc.nextLine();
		System.out.println("enter units consumed:");
		int units=sc.nextInt();
		
		double bill;
		
		if(units<=100) {
			bill =units*2;
		}
		else if(units<=200) {
			bill=(100*2)+(units-100)*3;
		}
		else {
			bill=(100*2)+(100*3)+(units-200)*5;
		}
		System.out.println("electrcity bill:");
		System.out.println("units consumed:"+units);
		System.out.println("bill amount:"+bill);
	}
}
