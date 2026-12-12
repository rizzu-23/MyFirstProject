package com.practice;
import java.util.Scanner;
public class CalculatorProgramUsingSwitch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the first number:");
		int n1=sc.nextInt();
		System.out.println("enter the second number:");
		int n2=sc.nextInt();
		System.out.println("enter your operation");
		System.out.println("1.addition:");
		System.out.println("\n2.substraction:");
		System.out.println("\n3.multiplication:");
		System.out.println("\n4.division");
		System.out.println("Choose a choice");
		int choice=sc.nextInt();
		switch(choice)
		{
			case 1:
				System.out.println("result="+(n1+n2));
			break;
			case 2:
				System.out.println("result:"+(n1-n2));
			break;
			case 3:
				System.out.println("result:"+(n1*n2));
			break;
			case 4:
				if(n2 != 0)
				{
					System.out.println("result:"+(n1/n2));
				}
				else
				{
					System.out.println("divided by zero error:"); 
				}
			break;
		 default:
			System.out.println("Invalid choice");



		} 

	}

}
