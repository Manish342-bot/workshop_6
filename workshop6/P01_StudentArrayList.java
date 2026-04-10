package workshop6;
import java.util.ArrayList;

public class P01_StudentArrayList {
	public static void main(String[] args) {
		
		// Initialize an empty ArrayList
        ArrayList<String> students = new ArrayList<>();

        // Add five student names
        students.add("Gorakh");
        students.add("Sishir");
        students.add("Samriddha");
        students.add("Anmol");
        students.add("Manish");

        System.out.println("Students before removal:");
        System.out.println(students);

        // Remove the student who withdrew
        students.remove("Sishir");

        System.out.println("\nStudents after Charlie withdrew:");
        System.out.println(students);
		
	}
}
