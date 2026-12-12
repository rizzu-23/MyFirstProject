package com.practice;
import java.util.Scanner;
public class Fibanocci {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the number of elements:");
		int num=sc.nextInt();
		int first=0;
		int second=1;
		for(int i=0;i<=num;i++)
		{
			System.out.println(first+" ");
			int next=first+second;
			first=second;
			second=next;
		}
		

	}

}
