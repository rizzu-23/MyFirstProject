package com.practice;

public class LengthOfLastWordInAString {
	public static int Length(String s)
	{
		String str=s.trim();
		int count=0;
		for(int i=str.length()-1;i>=0;i--) {
			if(str.charAt(i)!=' ') {
				count++;
			}
			else
			{
				break;
			}
		}
		return count;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="hello world";
				System.out.println(Length(s));

	}

}
