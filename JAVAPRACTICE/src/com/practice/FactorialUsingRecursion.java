package com.practice;

public class FactorialUsingRecursion {
	static int fact(int n)
	{
		if(n==0 || n==1)
			return n;
		return n*fact(n-1);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=5;
		long result=fact(n);
		System.out.println("fatoial of"+n+"is:"+result);
	}

}
