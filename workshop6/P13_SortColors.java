package workshop6;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;


public class P13_SortColors {
	
	public static void main(String[] args) {

        ArrayList<String> colors = new ArrayList<>(
            Arrays.asList("Blue", "Red", "Green", "Yellow", "Purple", "Orange")
        );

        System.out.println("Original list    : " + colors);

        // Sort in ascending order
        Collections.sort(colors);
        System.out.println("Ascending order  : " + colors);

        // Sort in descending order
        colors.sort(Collections.reverseOrder());
        System.out.println("Descending order : " + colors);
    }

}
