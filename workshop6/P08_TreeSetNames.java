package workshop6;

import java.util.TreeSet;

public class P08_TreeSetNames {
	public static void main(String[] args) {
		
		TreeSet<String> names = new TreeSet<>();

        names.add("Manish");
        names.add("Aayush");
        names.add("Saurab");
        names.add("Bikram");
        names.add("Aman");    // duplicate – TreeSet ignores it
        names.add("Sumit");

        System.out.println("TreeSet (unique, alphabetical order):");
        for (String name : names) {
            System.out.println("  " + name);
        }

        System.out.println("\nSize  : " + names.size());
        System.out.println("First : " + names.first());
        System.out.println("Last  : " + names.last());
	}

}
