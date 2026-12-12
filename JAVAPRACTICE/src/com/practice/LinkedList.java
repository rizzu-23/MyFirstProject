package com.practice;

//import org.w3c.dom.Node;

public class LinkedList {
	static class Node{
		int data;
		Node next;
		Node(int data)
		{
			this.data=data;
			this.next=null;
		}
	}
	
	public static void main(String[] args)
	{
		System.out.println("Hello world");
		Node first=new Node(5);
		Node second =new Node(10);
		Node third=new Node(15);
		first.next=second;
		second.next=third;
		int count=0;
		Node temp=first;
		while(temp != null)
		{
			count++;
			temp=temp.next;
		}
		System.out.println("Total nodes = "+count);
	}
}
