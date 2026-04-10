package workshop6;

import java.util.Arrays;
import java.util.Collections;

public class P12_SortIntegers {
	
	public static void main(String[] args) {

        int[] arr = {5, 2, 8, 1, 9, 3, 7, 4, 6};
        System.out.println("Original array   : " + Arrays.toString(arr));

        // Sort in ascending order
        Arrays.sort(arr);
        System.out.println("Ascending order  : " + Arrays.toString(arr));

        // Sort in descending order (requires Integer[] not int[])
        Integer[] boxed = {5, 2, 8, 1, 9, 3, 7, 4, 6};
        Arrays.sort(boxed, Collections.reverseOrder());
        System.out.println("Descending order : " + Arrays.toString(boxed));
    }

}
