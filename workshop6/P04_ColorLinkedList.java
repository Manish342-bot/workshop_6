package workshop6;

import java.util.Collections;
import java.util.LinkedList;

public class P04_ColorLinkedList {
	public static void main(String[] args) {
		
		LinkedList<String> colors = new LinkedList<>();

        // Insert five colors
        colors.add("Red");
        colors.add("Blue");
        colors.add("Green");
        colors.add("Yellow");
        colors.add("Purple");

        // 1. Iterate and print all colors
        System.out.println("All colors:");
        for (String color : colors) {
            System.out.println("  " + color);
        }

        // 2. Check if "Red" exists
        System.out.println("\nContains 'Red'?   " + colors.contains("Red"));
        System.out.println("Contains 'Pink'?  " + colors.contains("Pink"));

        // 3. Shuffle and print
        Collections.shuffle(colors);
        System.out.println("\nAfter shuffle:");
        System.out.println(colors);

        // 4. Sort in ascending order and print
        Collections.sort(colors);
        System.out.println("\nSorted in ascending order:");
        System.out.println(colors);
	}

}
