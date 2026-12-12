package com.practice;
import java.util.Scanner;
public class ArmstrongNumber {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a number:");
		int num=sc.nextInt();
		int temp=num;
		int rev=0;
		while(num != 0)
		{
			int rem=num%10;
			rev=rev+(rem*rem*rem);
			num=num/10;
		}if(temp==rev)
		{
			System.out.println("Armstrong number...");
		}
		else
		{
			System.out.println("not a Armstrong number");
		}

	}

}
