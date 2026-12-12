package com.practice;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;
public class ReverseNumberUsindArrayList {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<Integer> list=new ArrayList<>();
		//Scanner sc=new Scanner(System.in);
		//System.out.println("enter a num:");
		//int num=sc.nextInt();
		list.add(10);
		list.add(20);
		list.add(30);
		list.add(40);
		list.add(50);
		System.out.println("original list:"+list);
		Collections.reverse(list);
		System.out.println("reversed list:"+list);
	}

}
