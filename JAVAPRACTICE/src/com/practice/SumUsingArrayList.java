package com.practice;
import java.util.ArrayList;
public class SumUsingArrayList {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<Integer> list=new ArrayList<>();
		list.add(10);
		list.add(20);
		list.add(30);
		list.add(40);
		int sum=0;
		for(int i=0;i<list.size();i++)
		{
			sum=sum+list.get(i);
		}
		System.out.println("ArrayList:"+list);
		System.out.println("Sum of elements:"+sum);
	}

}
