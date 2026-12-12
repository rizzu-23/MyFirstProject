package com.practice;
import java.util.ArrayList;
public class MaxElementUsingArrayList {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<Integer> list=new ArrayList<>();
		list.add(30);
		list.add(124);
		list.add(570);
		list.add(20);
		list.add(29);
		System.out.println("Original list:"+list);
		int large=list.get(0);
		for(int i=0;i<list.size();i++)
		{
			if(list.get(i)>large)
			{
				large=list.get(i);
			}
		}
		System.out.println("largest element is:"+large);
	}

}
