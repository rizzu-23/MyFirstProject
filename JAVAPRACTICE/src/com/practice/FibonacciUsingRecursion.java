package com.practice;

public class FibonacciUsingRecursion {
	static int fibonacci(int n)
	{
		if(n==0 || n==1)
			return n;
		return fibonacci(n-1)+fibonacci(n-2);
	} 

	public static void main(String[] args) {
		// TODO Auto-generated method 
int n=10;
System.out.println("fibonacci series:");
for(int i=0;i<n;i++)
{
	System.out.print(fibonacci(i)+" ");
}

	}

}
