package workshop6;

import java.util.Stack;

public class P05_TaskStack {
	public static void main(String[] args) {
		
		Stack<String> stack = new Stack<>();

        // Step 1: Push "Read", "Write", "Code"
        stack.push("Read");
        stack.push("Write");
        stack.push("Code");
        System.out.println("After pushing Read, Write, Code:");
        System.out.println(stack);

        // Step 2: Pop a task from the stack
        String popped = stack.pop();
        System.out.println("\nPopped task: " + popped);
        System.out.println("Stack now  : " + stack);

        // Step 3: Push "Debug" and "Test"
        stack.push("Debug");
        stack.push("Test");
        System.out.println("\nAfter pushing Debug, Test:");
        System.out.println(stack);

        // Step 4: Peek at the top task
        System.out.println("\nPeek (top task, not removed): " + stack.peek());

        // Step 5: Print the final stack
        System.out.println("\nFinal stack (bottom to top):");
        System.out.println(stack);
	}

}
