package workshop6;

import java.util.HashMap;
import java.util.Map;

public class P10_ContactHashMap {
	
	public static void main(String[] args) {

        HashMap<String, String> contacts = new HashMap<>();

        // Add contacts (name -> phone number)
        contacts.put("Aayush",   "9820304050");
        contacts.put("Bishal",   "9810302550");
        contacts.put("Karan",    "9825505870");
        contacts.put("Rahul",    "9816318012");
        contacts.put("Simant",   "9855652221");

        // Print all contacts
        System.out.println("All Contacts:");
        System.out.println("----------------------------------");
        for (Map.Entry<String, String> entry : contacts.entrySet()) {
            System.out.println("Name: " + entry.getKey() + " | Phone: " + entry.getValue());
        }

        // Search for a specific contact
        String search = "Rahul";
        System.out.println("\nSearching for: " + search);
        if (contacts.containsKey(search)) {
            System.out.println("Phone number: " + contacts.get(search));
        } else {
            System.out.println("Contact not found.");
        }
    }

}
