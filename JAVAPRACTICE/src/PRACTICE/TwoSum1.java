package PRACTICE;
import java.util.*;
public class TwoSum1 {
	public static int[] twosum(int[] nums,int target)
	{
		HashMap<Integer,Integer> hm=new HashMap<Integer,Integer>();
		for(int i=0;i<nums.length;i++)
		{
			int req_num=target-nums[i];
			if(hm.containsKey(req_num))
			{
				int[] arr= {hm.get(req_num),i};
				return arr;
			}
			else
			{
				hm.put(nums[i],i);
			}
		}
		return null;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] nums= {2,11,7};
		int target=9;
		System.out.println(Arrays.toString(twosum(nums,target)));
		

	}

}
