package com.practice;
import java.util.Scanner;
public class ReverseEachWordInAString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a string:");
		String str=sc.nextLine();
		String rev="";
		for(int i=0;i<str.length();i++)
		{
			char ch=str.charAt(i);
			if(ch != ' ') {
				rev=ch+rev;
			}
			else
			{
				System.out.print(rev+" ");
				rev="";
			}
		}
		System.out.print(rev);
	}

}
