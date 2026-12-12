package com.practice;
import java.util.Scanner;
public class CountEvenOddInMatrix {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the rows of an matrix:");
		int r=sc.nextInt();
		System.out.println("enter the columns of an matrix:");
		int c=sc.nextInt();
		int[][] arr=new int[r][c];
		System.out.println("enter the matrix elements:");
		for(int i=0;i<r;i++)
		{
			for(int j=0;j<c;j++)
			{
				arr[i][j]=sc.nextInt();
			}

		}
		int even=0;
		int odd=0;
		for(int i=0;i<r;i++)
		{
			for(int j=0;j<c;j++)
			{
				if(arr[i][j]%2==0)
				{
					even++;
				}
				else
				{
				odd++;
				}
			}
		}
		System.out.println("number of even:"+even);
		System.out.println("number of odd:"+odd);

	}
}