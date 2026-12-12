package PRACTICE;
import java.util.Scanner;
public class CountPosNegInMatrix {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the size of an array:");
		int num=sc.nextInt();
		int[][] arr=new int[num][num];
		System.out.println("enter the array elements:");
		for(int i=0;i<num;i++)
		{
			for(int j=0;j<num;j++)
			{
				arr[i][j]=sc.nextInt();
			}
		}
		int pos=0;
		int neg=0;
		int zero=0;
		for(int i=0;i<num;i++)
		{
			for(int j=0;j<num;j++)
			{
				if(arr[i][j]>0)
				{
					pos++;
				}
				else if(arr[i][j]<0)
				{
					neg++;
				}
				else
				{
					zero++;
				}
			}
		}
		System.out.println("No.of pos:"+pos);
		System.out.println("No.of neg:"+neg);
		System.out.println("No.of zeros:"+zero);

	}

}
