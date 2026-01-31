package collection.Stack;

import java.util.Stack;

public class StackProgram {
	public static void main(String[] args) {
		Stack s = new Stack();
		s.push("A");
		s.push("10");
		s.push("78");
		s.push("B");
		System.out.println(s);
		System.out.println(s.pop());
		System.out.println(s);
		System.out.println(s.peek());
		System.out.println(s);
		System.out.println(s.empty());
		System.out.println(s.search("A"));
		System.out.println(s.search(1));
	}
}