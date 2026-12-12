package com.practice;
import java.util.Scanner;
public class LinearSearch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the size:");
		int num=sc.nextInt();
		int[] arr=new int[num];
		System.out.println("enter the elements of an array");
		for(int i=0;i<arr.length;i++)
		{
			arr[i]=sc.nextInt();
		}
		System.out.println("enter a key element:");
		int key=sc.nextInt();
		boolean found=false;
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]==key)
			{
				System.out.println("element found at index:"+i);
				found=true;
				break;
			}
			if(!found)
			{
				System.out.println("element not found");
				
			}
		}
		
	}

}
