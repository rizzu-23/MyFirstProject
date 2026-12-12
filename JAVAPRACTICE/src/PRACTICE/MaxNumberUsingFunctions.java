package PRACTICE;
import java.util.Scanner;
public class MaxNumberUsingFunctions {
	void max(int a,int b)
	{
		if(a>b)
		{
			System.out.println("a is greatest");
		}
		else
		{
			System.out.println("b is greatest");
		}
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the value of a:");
		int a=sc.nextInt();
		System.out.println("enter the value of b:");
		int b=sc.nextInt();
		MaxNumberUsingFunctions obj=new MaxNumberUsingFunctions();
		obj.max(a, b);
		

	}

}
