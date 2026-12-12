package PRACTICE;

public class SumOfNnumbersUsingRecursion {
	static int sum(int n)
	{
		if(n==0)
			return 0;
		return n+sum(n-1);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=5;
		int result=sum(n);
		System.out.println("sum="+result);

	}

}
