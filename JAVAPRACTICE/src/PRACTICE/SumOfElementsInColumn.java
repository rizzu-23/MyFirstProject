package PRACTICE;
import java.util.Scanner;
public class SumOfElementsInColumn {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the size of an array:");
		int n=sc.nextInt();
		int[][] arr=new int[n][n];
		System.out.println("enter the array elements:");
		for(int i=0;i<n;i++)
		{
			for(int j=0;j<n;j++)
			{
				arr[i][j]=sc.nextInt();
			}
		}
		for(int j=0;j<n;j++)
		{
		int sum=0;
			for(int i=0;i<n;i++)
			{
				sum=sum+arr[i][j];
			}
			System.out.println("sum of column"+(j+1)+"="+sum);
		}

	}

}
