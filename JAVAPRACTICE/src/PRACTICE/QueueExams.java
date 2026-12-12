package PRACTICE;
 import java.util.*;
public class QueueExams {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Queue<Integer> queue=new LinkedList<>();
		queue.offer(5);
		queue.offer(10);
		System.out.println(queue);
		System.out.println("top most element is:"+queue.peek());

	}

}
