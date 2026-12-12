package com.practice;
import java.util.Scanner;
public class CountUpperLower {

	public static void main(String[] args) {
		// TODO Auto-generated9 method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the string:");
		String str=sc.nextLine();
		int upper=0;
		int lower=0;
		for(int i=0;i<str.length();i++)
		{
			char ch=str.charAt(i);
			if(ch>='A' && ch<='Z')
				upper++;
			else if(ch>='a' && ch<='z')
				lower++;
		}
		System.out.println("upper count:"+upper);
		System.out.println("lower count:"+lower);

	}

}
