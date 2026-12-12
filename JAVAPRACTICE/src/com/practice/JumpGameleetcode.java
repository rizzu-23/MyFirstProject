package com.practice;

public class JumpGameleetcode {
	public static boolean jumpgame(int[] nums)
	{
		int lastpos=nums.length-1;
		for(int i=nums.length-2;i>=0;i--)
		{
			if(i+nums[i]>=lastpos)
			{
				lastpos=i;
			}
		}
		return lastpos==0;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] nums= {1,2,1,0,4};
		System.out.println(jumpgame(nums));

	}

}
