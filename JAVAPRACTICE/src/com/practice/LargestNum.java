package com.practice;
import java.util.Scanner;
public class LargestNum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the size of an array:");
		int n=sc.nextInt();
		int[] arr=new int[n]; 
		System.out.println("array elements are:");
		for(int i=0;i<arr.length;i++)
		{
			arr[i]=sc.nextInt();
		}
		int large=arr[0];
		for(int i=0;i<arr.length;i++)
		{
		if(arr[i]>large)
		{
			large=arr[i];
		}
		}
		System.out.println("largest number is:"+large);
		
			}

}
