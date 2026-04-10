package workshop6;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class P14_BinarySearch {
	
	public static void main(String[] args) {

        ArrayList<Integer> list = new ArrayList<>(
            Arrays.asList(3, 7, 1, 9, 4, 6, 2, 8, 5)
        );

        System.out.println("Original list : " + list);

        // Must sort before binary search
        Collections.sort(list);
        System.out.println("Sorted list   : " + list);

        // Search for an existing element
        int target1 = 6;
        int index1 = Collections.binarySearch(list, target1);
        System.out.println("\nSearching for " + target1 + "...");
        if (index1 >= 0) {
            System.out.println("Found " + target1 + " at index: " + index1);
        } else {
            System.out.println(target1 + " not found.");
        }

        // Search for a non-existing element
        int target2 = 10;
        int index2 = Collections.binarySearch(list, target2);
        System.out.println("\nSearching for " + target2 + "...");
        if (index2 >= 0) {
            System.out.println("Found " + target2 + " at index: " + index2);
        } else {
            System.out.println(target2 + " not found in the list.");
        }
    }

}
