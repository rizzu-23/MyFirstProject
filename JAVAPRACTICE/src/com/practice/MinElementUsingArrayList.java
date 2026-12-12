package com.practice;
import java.util.ArrayList;
public class MinElementUsingArrayList {

	public static void main(String[] args) {
		// TODO Auto-generated method sub
		ArrayList<Integer> list=new ArrayList<>();
		list.add(10);
		list.add(20);
		list.add(30);
		list.add(40);
		list.add(05);
		System.out.println(list);
		int small=list.get(0);
		for(int i=0;i<list.size();i++)
		{
			if(list.get(i)<small)
			{
				small=list.get(i);
			}
		}
		System.out.println(small);

	}

}
