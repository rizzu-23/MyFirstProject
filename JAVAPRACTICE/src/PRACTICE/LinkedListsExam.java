package PRACTICE;
import java.util.LinkedList;
public class LinkedListsExam {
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
	public void printlist()
	{
		if(head==null)
		{
			System.out.println("list is empty:");
			return;
		}
		Node currNode=head;
		while(currNode != null)
		{
		System.out.print(currNode.data+"->");
			currNode=currNode.next;
		}
		System.out.println("null");
	}
	public static void main(String[] args)
	{
		LinkedListsExam list=new LinkedListsExam();
		list.AddFirst("30");
		list.AddFirst("20");
		list.AddFirst("10");
		list.printlist();
		
		
	}
}
