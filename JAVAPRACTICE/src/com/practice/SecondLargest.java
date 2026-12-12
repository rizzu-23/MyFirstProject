package com.practice;
import java.util.Scanner;
public class SecondLargest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the size of an array:");
		int num=sc.nextInt();
		int[] arr=new int[num];
		System.out.println("enter the elements of an array:");
		for(int i=0;i<arr.length;i++)
		{
			arr[i]=sc.nextInt();
		}
		int largest=arr[0];
		int secondLargest=arr[0];
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]>largest)
			{
				largest=arr[i];
			}
		}
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]>secondLargest && arr[i] != largest) 
			{
				secondLargest=arr[i];
			}
		}
		System.out.println("second largest number is:"+secondLargest);
	}

}
