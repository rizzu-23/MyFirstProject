package com.practice;

public class FirstOccurenceOfWordInAString28 {
	public static int strstr(String haystack,String needle)
	{
		for(int i=0;i<haystack.length()-needle.length()+1;i++)
		{
			if(haystack.charAt(i)==needle.charAt(0))
			{
				if(haystack.substring(i,needle.length()+i).equals(needle))
				{
					return i;
				}
			}
		}
		return -1;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String haystack="sadbutsad";
		String needle="but";
		System.out.println(strstr(haystack,needle));

	}

}
