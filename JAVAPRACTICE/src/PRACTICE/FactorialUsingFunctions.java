package PRACTICE;
import java.util.Scanner;
public class FactorialUsingFunctions {
	 static int factorial(int num)
	{
		if(num==0)
			return 1;
		int fact=1;
		for(int i=1;i<=num;i++)
		{
			fact=fact*i;
		}
		return fact;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a number:");
		int num=sc.nextInt();
		if(num<0)
		{
			System.out.println("negative numbers cannot have factorial value");
		}
		else
		{
			int result=factorial(num);
			System.out.println("factorial of "+num+"is:"+result);
		}
	}
}
		