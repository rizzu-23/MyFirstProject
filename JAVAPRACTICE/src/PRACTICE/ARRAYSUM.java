package PRACTICE;

import java.util.Scanner;
public class ARRAYSUM {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter number of rows:");
		int rows=sc.nextInt();
		System.out.println("enter the number of columns");
		int cols=sc.nextInt();
		int[][] matrix=new int[rows][cols];
		System.out.println("enter array elements:");
		int sum=0;
		for(int i=0;i<rows;i++)
		{
			for(int j=0;j<cols;j++)
			{
				matrix[i][j]=sc.nextInt();
				sum=sum+matrix[i][j];
			}
		}
		System.out.println("sum is:"+sum);
	
	}

}
