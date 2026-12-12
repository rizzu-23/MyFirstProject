package com.practice;
import java.util.HashMap;
import java.util.Map;
public class Hashmap {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		HashMap<String,Integer> map=new HashMap<>();
		map.put("China", 120);
		map.put("India", 60);
		map.put("Indonesia", 30);
		System.out.println(map);
		if(map.containsKey("China"));
		{
			System.out.println("key is present");
		}if(!map.containsKey("China"))
		{ 
			System.out.println("Key is not present");
		}
		System.out.println(map.get("China"));
		for(Map.Entry <String,Integer> e : map.entrySet())
		{
			System.out.println(e.getKey());
			System.out.println(e.getValue());
		}
		map.remove("China");
System.out.println(map);
	}
}