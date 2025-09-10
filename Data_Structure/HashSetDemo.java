package Data_Structure;
import java.util.HashSet;   // Importing Java's HashSet

public class HashSetDemo {
    public static void main(String[] args) {
        HashSet<String> hashSet = new HashSet<>();

        // Adding elements (duplicates will be ignored automatically)
        hashSet.add("Puja");
        hashSet.add("Lokesh");
        hashSet.add("Venkatesh");
        hashSet.add("Puja");
        hashSet.add("Lokesh");
        hashSet.add("Venkatesh");

        // Print values (HashSet stores unique elements, order is not guaranteed)
        for (String st : hashSet) {
            System.out.println("Value: " + st);
        }
    }
}
