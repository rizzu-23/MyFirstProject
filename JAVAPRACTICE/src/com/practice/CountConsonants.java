package com.practice;
import java.util.Scanner;

public class CountConsonants {
	public static void main(String[] args)
	{
		// TODO Auto-generated method stub
				Scanner sc=new Scanner(System.in);
				System.out.println("enter a string:");
				String s=sc.nextLine();
				int count=0;
				for(int i=0;i<s.length();i++)
				{
					char ch=Character.toLowerCase(s.charAt(i));
				if(!(ch=='a' || ch=='e' || ch=='i' || ch=='o'  || ch=='u' ))
				{
					count++;
				}
				}
				System.out.println("number of vowels:"+count);
			}
		}
