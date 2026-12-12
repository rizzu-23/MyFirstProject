package com.practice;
public class ParameterAndReturnType {
	int add(int a,int b)
	{
		return a+b;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ParameterAndReturnType obj=new ParameterAndReturnType();
		int result=obj.add(10,20);
		System.out.println(result);

	}

}
