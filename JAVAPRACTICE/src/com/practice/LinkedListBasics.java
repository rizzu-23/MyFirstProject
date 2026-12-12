package com.practice;
public class LinkedListBasics {
	Node head;
	class Node
	{
		String data;
		Node next;
		Node(String data)
		{
			this.data=data;
			this.next=null;
		}
	}
	public void AddFirst(String data)
	{
		Node newNode=new Node(data);
		if(head==null)
		{
			head=newNode;
			return;
		}
		newNode.next=head;
		head=newNode;
	}
	public void AddLast(String data) {
		Node newNode=new Node(data);

		if(head==null)
		{
			head=newNode;
			return;
		}
		Node currentNode=head;
		while(currentNode.next != null)
		{
			currentNode=currentNode.next;
		}
		currentNode.next=newNode;
	}
	public void Deletefirst()
	{
		if(head==null)
		{
			System.out.println("list is empty");
			return;
		}
		head=head.next;
	}
	public void DeleteLast()
	{
		if(head==null)
		{
			System.out.println("list is empty");
			return;
		}
		if(head.next==null)
		{
			head=null;
			return;
		}
		Node secondLast=head;
		Node lastNode=head.next;
		while(lastNode.next != null)
		{
			lastNode=lastNode.next;
			secondLast=secondLast.next;
		}
		secondLast.next=null;
	}
	public void reverseIterate()
	{
		if(head==null || head.next==null)
		{
			return;
		}
		Node prevNode=head;
		Node currNode=head.next;
		while(currNode != null)
		{
			Node nextNode=currNode.next;
			currNode.next=prevNode;
			//update
			prevNode=currNode;
			currNode=nextNode;
		}
		head.next=null;
		head=prevNode;
	}
	public Node reverseRecursive(Node head)
	{
		if(head==null || head.next==null)
		{
			return head;
		}
		Node newHead=reverseRecursive(head.next);
		head.next.next=head;
		head.next=null;
		return newHead;
	}
	public void printList()
	{
		// currentNode=new Node(data);
		//Node newNode=new Node(data);

		if(head==null)
		{
			System.out.println("list is empty");
			return;
		}
		Node currentNode=head;
		while(currentNode != null) {
			System.out.print(currentNode.data+"->");
			currentNode=currentNode.next;
		}
		System.out.println("null");
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		LinkedListBasics list=new LinkedListBasics();
		list.AddLast("1");
		list.AddLast("2");
		list.AddLast("3");
		list.AddLast("4");
		list.printList();
		list.reverseIterate();
		//list.Deletefirst();
		list.printList();
		list.head=list.reverseRecursive(list.head);
		//list.DeleteLast();
		list.printList();
		//


	}

}

