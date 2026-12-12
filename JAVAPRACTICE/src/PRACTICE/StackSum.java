package PRACTICE;
import java.util.*;
public class StackSum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Stack<Integer> stack=new Stack<>();
		stack.push(10);
		stack.push(20);
		stack.push(30);
		int sum=0;
		while(!stack.isEmpty())
		{
			sum=sum+stack.pop();
		}
		System.out.println(sum);
	}

}
