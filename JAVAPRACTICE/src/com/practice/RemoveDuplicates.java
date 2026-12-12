package com.practice;
import java.util.Scanner;
public class RemoveDuplicates {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the size of n array:");
		int num=sc.nextInt();
		int[] arr=new int[num];
		System.out.println("enter the array elements:");

		for(int i=0;i<arr.length;i++)
		{
			arr[i]=sc.nextInt();
		}
		int count=0;
		System.out.println("after removing duplicates:");
		for(int i=0;i<arr.length;i++)
		{
			boolean duplicate=false;
			for(int j=0;j<i;j++)
			{
				if(arr[i]==arr[j])
				{
					duplicate=true;
					//count++;
					//System.out.println("count is:");
					//System.out.println(count);
					break;
				}
			}
			if(!duplicate)
			{
				System.out.println(arr[i]+"");
			}
		}

	}

}
