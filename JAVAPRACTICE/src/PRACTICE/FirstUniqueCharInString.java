package PRACTICE;

public class FirstUniqueCharInString {
	static int firstunique(String s)
	{
		int[] freq=new int[26];
		char[] chars=s.toCharArray();
		for(int i=0;i<chars.length;i++)
		{
			freq[chars[i]-'a']++;
		}
		for(int i=0;i<chars.length;i++)
		{
			if(freq[chars[i]-'a']==1)
			{
				return i;
			}
		}
		return -1;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println(firstunique("leetcode"));

	}

}
