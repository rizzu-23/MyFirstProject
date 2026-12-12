package com.practice;

public class MajorityElementLeetcode {
	public static int majorityelement(int[] nums)
	{
		int count=0;
		int cand=0;
		for(int i=0;i<nums.length;i++)
		{
			if(count==0)
			{
				cand=nums[i];
			}
			if(cand==nums[i])
			{
				count++;
			}
			else
			{
				count--;
			}
		}
		return cand;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] nums= {3,2,3};
		System.out.println(majorityelement(nums));

	}

}
