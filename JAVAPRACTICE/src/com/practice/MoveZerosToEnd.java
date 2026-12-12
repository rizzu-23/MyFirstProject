package com.practice;
import java.util.Scanner;
public class MoveZerosToEnd {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the size of an array:");
		int num=sc.nextInt();
		int[] arr=new int[num];
		System.out.println("enter the number of elements:");
		for(int i=0;i<arr.length;i++)
		{
			arr[i]=sc.nextInt();
		}
		int index=0;
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i] !=0)
			{
				arr[index]=arr[i];
				index++;
			}
		}
		while(index<num)
		{
			arr[index]=0;
			index++;
		}
		System.out.print("Array after moving zeros to the end");
		for(int i=0;i<num;i++)
		{
			System.out.println(arr[i]+" ");
		}
	}

}
