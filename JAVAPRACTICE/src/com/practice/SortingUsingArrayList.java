package com.practice;
import java.util.ArrayList;
import java.util.Collections;
public class SortingUsingArrayList {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<Integer> list=new ArrayList<>();
		list.add(10);
		list.add(25);
		list.add(30);
		list.add(5);
		list.add(6);
		System.out.println("original list:"+list);
		Collections.sort(list);
		System.out.println("Sorted list:"+list);

	}

}
