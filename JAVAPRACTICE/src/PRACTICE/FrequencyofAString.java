package PRACTICE;
import java.util.Scanner;
public class FrequencyofAString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the string:");
		String s=sc.nextLine();
		System.out.println("enter the character to search:");
		char ch=sc.next().charAt(0);
		int count=0;
		for(int i=0;i<s.length();i++)
		{
			if(s.charAt(i)==ch)
			{
				count++;
			}
		}
		System.out.println("count of"+ch+"is:"+count);

	}

}
