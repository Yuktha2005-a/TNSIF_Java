package com.tsif.scannerprogram;
import java.util.Scanner;
public class ATMsystem {
	public static void main(String args[]) 
	{
		Scanner sc=new Scanner(System.in);
		double balance=10000;
		int choice=0;
		
		while(choice!=4) {
			System.out.println("atm menu");
			System.out.println("1. check balance");
			System.out.println("2.deposit money");
			System.out.println("3.money withdraw");
			System.out.println("4.exit");
			
			System.out.println("enter your choice:");
			choice=sc.nextInt();
			
			if(choice==1) {
				System.out.println("available balance:"+balance);
				
			}
			else if(choice==2) {
				System.out.println("enter deposit amount:");
				double deposit=sc.nextDouble();
				
				if(deposit>0) {
					balance=balance+deposit;
					System.out.println("deposit done");
					System.out.println("updated balance"+balance);
				}
				else {
					System.out.println("invalid deposit amt");
				}
			}
			else if(choice==3) {
				System.out.println("enter withdraw amt");
				double withdraw=sc.nextDouble();

	                if (withdraw > 0) {

	                    if (withdraw <= balance) {

	                        balance = balance - withdraw;

	                        System.out.println("Withdraw Successfully!");
	                        System.out.println("Remaining Balance: " + balance);

	                    }
	                    else {

	                        System.out.println("Insufficient Balance");

	                    }
	                }

	                
	                else {

	                    System.out.println("Invalid Withdraw Amount");

	                }

	            }
				
				

	            else if (choice == 4) {

	                System.out.println("Thank You! Visit Again.");

	            }
			
			

	            else {

	                System.out.println("Invalid Choice! Please Try Again.");

	            }
		}
		
			

	        

	        sc.close();
		
	}
}
