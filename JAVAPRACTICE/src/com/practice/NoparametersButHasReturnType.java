package com.practice;

public class NoparametersButHasReturnType {
	int getNumber()
	{
		return 100;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		NoparametersButHasReturnType obj=new NoparametersButHasReturnType();
		int result=obj.getNumber();
		System.out.println(result);

	}

}
