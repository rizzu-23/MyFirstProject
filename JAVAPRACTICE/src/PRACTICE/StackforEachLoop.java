package PRACTICE;
import java.util.*;
public class StackforEachLoop {

	public static void main(String[] args) {
		// TODO Auto-generated method 
		Stack<String> stack=new Stack<>();
		stack.push("java");
		stack.push("python");
		stack.push("c");
		for(String language:stack)
		{
			System.out.println(language);
		}

	}

}
