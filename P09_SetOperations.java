package workshop6;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class P09_SetOperations {

	public static Set<String> performUnion(Set<String> s1, Set<String> s2) {
        Set<String> union = new HashSet<>(s1);
        union.addAll(s2);
        return union;
    }

    public static Set<String> performIntersection(Set<String> s1, Set<String> s2) {
        Set<String> intersection = new HashSet<>(s1);
        intersection.retainAll(s2);
        return intersection;
    }

    public static Set<String> performDifference(Set<String> s1, Set<String> s2) {
        Set<String> difference = new HashSet<>(s1);
        difference.removeAll(s2);
        return difference;
    }

    public static void main(String[] args) {

        HashSet<String> set1 = new HashSet<>(Arrays.asList("Dog", "Cat", "Elephant", "Lion"));
        HashSet<String> set2 = new HashSet<>(Arrays.asList("Cat", "Giraffe", "Dog", "Monkey"));

        System.out.println("Set1         : " + set1);
        System.out.println("Set2         : " + set2);
        System.out.println("\nUnion        : " + performUnion(set1, set2));
        System.out.println("Intersection : " + performIntersection(set1, set2));
        System.out.println("Difference   : " + performDifference(set1, set2));
    }
}
