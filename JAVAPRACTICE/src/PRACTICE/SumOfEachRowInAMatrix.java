package PRACTICE;
import java.util.Scanner;
public class SumOfEachRowInAMatrix {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the size of an array:");
		int n=sc.nextInt();
		int[][] arr=new int[n][n];
		System.out.println("enter the matrix elements:");
		for(int i=0;i<n;i++)
		{
			for(int j=0;j<n;j++)
			{
				arr[i][j]=sc.nextInt();
			}
		}
		for(int i=0;i<n;i++)
		{
			int sum=0;
			for(int j=0;j<n;j++)
			{
				sum=sum+arr[i][j];
			}
			System.out.println("sum of each row:"+sum);

		}
	}

}
