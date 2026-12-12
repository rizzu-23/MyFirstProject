package PRACTICE;
public class RemoveELementLeetCode27 {
	public int removeElement(int nums[],int val)
	{
		int count=0;
		for(int i=0;i<nums.length;i++)
		{
			if(nums[i] != val)
			{
				nums[count]=nums[i];
				count++;
			}
		}
		return count;
	}
	 public static void main(String[] args) {

	        int[] nums = {3, 2, 2, 3};
	        int val = 3;

	        RemoveELementLeetCode27 obj = new RemoveELementLeetCode27();

	        int result = obj.removeElement(nums, val);

	        System.out.println("Count = " + result);

	        System.out.print("Array = ");

	        for (int i = 0; i < result; i++) {
	            System.out.print(nums[i] + " ");
	        }
	 }
}


