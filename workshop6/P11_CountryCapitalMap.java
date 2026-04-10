package workshop6;

import java.util.HashMap;
import java.util.Map;

public class P11_CountryCapitalMap {
	
	static void printMap(HashMap<String, String> map) {
        for (Map.Entry<String, String> entry : map.entrySet()) {
            System.out.println("  Country: " + entry.getKey() + " -> Capital: " + entry.getValue());
        }
    }

    static String getCapital(HashMap<String, String> map, String country) {
        return map.getOrDefault(country, "Not found");
    }

    static boolean containsCapital(HashMap<String, String> map, String capital) {
        return map.containsValue(capital);
    }

    public static void main(String[] args) {

        HashMap<String, String> countryCapitals = new HashMap<>();

        countryCapitals.put("Nepal",   "Biratnagar");
        countryCapitals.put("India",   "New Delhi");
        countryCapitals.put("USA",     "Washington D.C.");
        countryCapitals.put("France",  "Paris");
        countryCapitals.put("Japan",   "Tokyo");

        System.out.println("All country-capital pairs:");
        printMap(countryCapitals);

        System.out.println("\nCapital of Nepal  : " + getCapital(countryCapitals, "Nepal"));
        System.out.println("Capital of China  : " + getCapital(countryCapitals, "China"));

        System.out.println("\nContains 'Paris'?  " + containsCapital(countryCapitals, "Paris"));
        System.out.println("Contains 'Berlin'? " + containsCapital(countryCapitals, "Berlin"));

        System.out.println("\nIterating the map:");
        for (Map.Entry<String, String> entry : countryCapitals.entrySet()) {
            System.out.println("  " + entry.getKey() + " : " + entry.getValue());
        }
    }

}
