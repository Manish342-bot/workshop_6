package workshop6;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class P03_ArrayListRotate {
	public static void main(String[] args) {
		
		ArrayList<Integer> list = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5));
        int k = 2;

        System.out.println("Original list  : " + list);
        System.out.println("Rotate by      : " + k + " positions (right)");

        // Collections.rotate() rotates to the right by k positions
        
        Collections.rotate(list, k);

        System.out.println("After rotation : " + list);
		
	}

}
