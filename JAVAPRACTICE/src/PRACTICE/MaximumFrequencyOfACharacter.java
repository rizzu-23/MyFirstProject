package PRACTICE;
import java.util.*;
public class MaximumFrequencyOfACharacter {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a string:");
		String s=sc.nextLine();
		char Max_ch=' ';
		int Maxcount=0;
		for(int i=0;i<s.length();i++)
		{
			char ch=s.charAt(i);
			int count=0;
			for(int j=0;j<s.length();j++)
			{
				if(ch==s.charAt(j))
				{
					count++;
				}
			}
			if(count>Maxcount)
			{
				Maxcount=count;
				Max_ch=ch;
			}
		}
		
System.out.println("Character with maximum frequency:"+Max_ch);
System.out.println("frequency:"+Maxcount);
	}

}
