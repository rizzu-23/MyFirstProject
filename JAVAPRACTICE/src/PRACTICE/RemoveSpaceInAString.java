package PRACTICE;
import java.util.*;
public class RemoveSpaceInAString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a string:");
		String s=sc.nextLine();
		String result=" ";
		for(int i=0;i<s.length();i++)
		{
			if(s.charAt(i) != ' ')
			{
				result=result+s.charAt(i);
			}
		}
		System.out.println("after removing space:"+result);

	}

}
