package com.tns.basicprogramming;
import com.tnsit.packages.Test;

public class Demo {
	public static void main(String[] args) {
		Test t=new Test();
		System.out.println(t.u);
		System.out.println(t.d);
		//System.out.println(t.p); private can't be accessed in other package
		//System.out.println(t.pro); protected: Use inheritance to access
		//System.out.println(t.df); default can't be accessed in other package
	}
}
