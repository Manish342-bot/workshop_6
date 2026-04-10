package workshop6;

import java.util.ArrayDeque;


public class P07_PrinterQueue {
	public static void main(String[] args) {
		
		ArrayDeque<String> queue = new ArrayDeque<>();
		
		// Enqueue 3 print jobs
        queue.offer("Document1");
        queue.offer("Document2");
        queue.offer("Document3");
        System.out.println("Queue after adding 3 jobs:");
        System.out.println(queue);

        // Dequeue one print job from the front
        String printed = queue.poll();
        System.out.println("\nDequeued (printed): " + printed);
        System.out.println("Queue now         : " + queue);

        // Enqueue 2 more jobs
        queue.offer("Document4");
        queue.offer("Document5");
        System.out.println("\nQueue after adding Document4 and Document5:");
        System.out.println(queue);

        // Peek at the next job without removing
        System.out.println("\nNext job to print (peek): " + queue.peek());

        // Print all remaining jobs
        System.out.println("\nAll jobs in queue:");
        for (String job : queue) {
            System.out.println("  " + job);
        }
	}

}
