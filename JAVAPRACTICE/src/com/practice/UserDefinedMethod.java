package com.practice;
import java.util.Scanner;
public class UserDefinedMethod {
	//void square(int n)
	static int square(int n)
	{
		//int num=n*n;
		//System.out.println("Square is:"+num);
		return n*n;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a num:");
		int n=sc.nextInt();
		//UserDefinedMethod obj=new UserDefinedMethod();
		int result=square(n);
		System.out.println("square is:"+result);


	}

}
