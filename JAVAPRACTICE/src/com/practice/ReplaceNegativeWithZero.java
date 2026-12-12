package com.practice;
import java.util.Scanner;
public class ReplaceNegativeWithZero {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the size of an array:");
		int n=sc.nextInt();
		int[] arr=new int[n];
		System.out.println("enter the array elements:");
		for(int i=0;i<arr.length;i++)
		{
			arr[i]=sc.nextInt();
		}
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]<0)
			{
				arr[i]=0;
			}

		}
		System.out.println("after replacement");
		for(int i=0;i<arr.length;i++)
		{
			System.out.println(arr[i]+"");
		}

	}
}
