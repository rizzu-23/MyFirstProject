package com.rizzu;
import java.util.*;
public class SlidingWindowMax {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the size of an array:");
		int n=sc.nextInt();
		int[] arr=new int[n];
		System.out.println("enter the array elements:");
		for(int i=0;i<arr.length;i++)
		{
			arr[i]=sc.nextInt();
		}
		System.out.println("enter k value:");
		int k=sc.nextInt();
		Deque<Integer> dq=new LinkedList<>();
		for(int i=0;i<k;i++)
		{
			while(!dq.isEmpty() && arr[dq.peekLast()]<=arr[i])
			{
				dq.removeLast();
			}
			dq.addLast(i);
		}
		for(int i=k;i<n;i++)
		{
			System.out.println(arr[dq.peekFirst()]+" ");
			while(!dq.isEmpty() && arr[dq.peekFirst()]<=i-k )
			{
				dq.removeFirst();
			}
			while(!dq.isEmpty()&&arr[ dq.peekLast()]<=arr[i])
			{
				dq.removeLast();
			}
			dq.addLast(i);
		}
		System.out.print(dq.peekFirst());
	}

}
