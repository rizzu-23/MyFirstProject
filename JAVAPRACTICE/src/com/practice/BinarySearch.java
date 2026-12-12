package com.practice;
import java.util.Scanner;
public class BinarySearch {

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
		System.out.println("enter the key element:");
		int key=sc.nextInt();
		int low=0;
		int high=arr.length-1;
		boolean found=false;
		while(low<=high) {
			int mid=(low+high)/2;
			if(arr[mid]==key)
			{
				System.out.println("key element found at index:"+mid);
				found=true;
				break;
			}
			else if(key<arr[mid])
			{
				high=mid-1;
			}
			else
			{
				low=mid+1;
			}
			if(!found)
			{
				System.out.println("element not found");
			}
		}
	}

}
