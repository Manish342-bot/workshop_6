package workshop6;
import java.util.LinkedList;

public class P02_LinkedListInsert {
	public static void main(String[] args) {
		
		LinkedList<Integer> list = new LinkedList<>();

        // Check if empty before adding
		
        System.out.println("Is the list empty? " + list.isEmpty());

        // Insert at first and last positions
        
        list.addLast(100);   // [100]
        list.addLast(12);   // [100, 12]
        list.addFirst(5);   // [5, 100, 12]
        list.addFirst(11);   // [11, 5, 100, 12]
        list.addLast(8);   // [11, 5, 100, 12, 8]

        System.out.println("\nLinkedList after insertions:");
        System.out.println(list);

        // Check if empty after adding
        
        System.out.println("\nIs the list empty? " + list.isEmpty());

        System.out.println("First element : " + list.getFirst());
        System.out.println("Last element  : " + list.getLast());	
	}

}
