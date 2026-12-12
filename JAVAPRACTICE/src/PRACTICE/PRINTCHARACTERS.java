package PRACTICE;
import java.util.Scanner;
public class PRINTCHARACTERS {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a string:");
		String s=sc.nextLine();
		//System.out.println("characters are:");
		for(int i=0;i<s.length();i++)
		{
			System.out.print(s.charAt(i));
		}
		

	}

}
