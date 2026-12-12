package com.practice;

public class RemoveDuplicatesFromSortedArray {
	public static int removeduplicates(int[] nums)
	{
		int count=1;
		for(int i=1;i<nums.length;i++)
		{
			if(nums[i] != nums[i-1])
			{
				nums[count]=nums[i];
				count++;
			}
		}
		return count;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] nums= {1,1,2,2,3};
		System.out.println(removeduplicates(nums));

	}

}
