package com.practice;

public class RemoveDuplicatesFromSortedArray11 {
	public static int removeduplicatesfromsortedarray(int[] nums)
	{
		int count=0;
		for(int i=0;i<nums.length;i++)
		{
			if(count<2 || nums[i] != nums[i-2])
			{
				nums[count]=nums[i];
				count++;
			}
		}
		return count;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] nums= {1,1,2,2,2,3,};
		System.out.println(removeduplicatesfromsortedarray(nums));
		for(int i=0;i<nums.length;i++)
		{
			System.out.print(nums[i]+" ");
		}

	}

}
