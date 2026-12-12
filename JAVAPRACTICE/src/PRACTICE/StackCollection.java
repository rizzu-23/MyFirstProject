package PRACTICE;
import java.util.*;
public class StackCollection {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Stack<Integer> stack=new Stack<>();
		stack.push(10);
		stack.push(20);
		stack.push(30);
		stack.push(40);
		System.out.println(stack);
		//System.out.println("Removed:"+stack.pop());
		//System.out.println(stack);
		System.out.println("top element:"+stack.peek());
		System.out.println(stack);
System.out.println("size:"+stack.size());
System.out.println(stack.search(30));

	}

}
