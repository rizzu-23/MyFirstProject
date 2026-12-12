package PRACTICE;
import java.util.*;
public class QueueCollections {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Queue<Integer> q=new LinkedList<>();
		q.offer(10);
		q.offer(20);
		q.offer(30);
		System.out.println(q);
		System.out.println("Removed:"+q.poll());
		System.out.println(q);
		System.out.println("removed:"+q.remove());
		System.out.println(q);
		Queue<String> q1=new LinkedList<>();
		q1.offer("c");
		q1.offer("python");
		q1.offer("java");
		System.out.println(q1);
		System.out.println("Removed:"+q1.poll());
		System.out.println(q1);
		System.out.println("top element:"+q1.peek());
		}

}
