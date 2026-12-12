package PRACTICE;
import java.util.*;
public class ContainsDuplicate217 {
	public static boolean containsduplicates(int[] nums)
	{
		Map<Integer,Integer> hm=new HashMap<Integer,Integer>();
		for(int i=0;i<nums.length;i++)
		{
			if(hm.containsKey(nums[i]))
			{
				return true;
			}
			else
			{
				hm.put(nums[i],i);
			}
		}
		return false;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] nums= {1,2,3,4};
		System.out.println(containsduplicates(nums));

	}

}
