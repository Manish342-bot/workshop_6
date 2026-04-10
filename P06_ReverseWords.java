package workshop6;

import java.util.Stack;


public class P06_ReverseWords {
	public static void main(String[] args) {
		
		String sentence = "Hello World";
        Stack<String> stack = new Stack<>();

        // Push each word onto the stack
        String[] words = sentence.split(" ");
        for (String word : words) {
            stack.push(word);
        }

        // Pop words to get them in reverse order
        StringBuilder reversed = new StringBuilder();
        while (!stack.isEmpty()) {
            reversed.append(stack.pop());
            if (!stack.isEmpty()) {
                reversed.append(" ");
            }
        }

        System.out.println("Original : " + sentence);
        System.out.println("Reversed : " + reversed);
	}

}
