package com.practice;
import java.util.HashSet;
import java.util.Iterator;


public class Hashsetjava {

		public static void main(String[] args) {
			// TODO Auto-generated method stub
			HashSet<Integer> set=new HashSet<>();
			set.add(1);
			set.add(2);
			set.add(3);
			set.add(1);
			System.out.println(set);
			System.out.println("size of set is:"+set.size());
			//search
			if(set.contains(1))
			{
				System.out.println("set contains 1");
			}
			if(!set.contains(6))
			{
				System.out.println("set does not contains 6");
			}
			//remove
			set.remove(1);
			if(!set.contains(1))
			{
				System.out.println("set does not contain 1- we deleted");
			}
			Iterator it=set.iterator();
			while(it.hasNext())
			{
				System.out.println(it.next());
			}
		}

	}

