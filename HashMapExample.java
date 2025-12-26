import java.util.HashMap;

public class HashMapExample {
    public static void main(String[] args) {
        // Create a HashMap to store key-value pairs
        HashMap<String, Integer> map = new HashMap<>();

        // 1. Adding elements to the HashMap
        map.put("apple", 1);
        map.put("banana", 2);
        map.put("orange", 3);

        // Display the HashMap
        System.out.println("HashMap after adding elements: " + map);

        // 2. Searching for an element by key
        String keyToSearch = "banana";
        if (map.containsKey(keyToSearch)) {
            int value = map.get(keyToSearch);
            System.out.println("Found '" + keyToSearch + "' with value: " + value);
        } else {
            System.out.println("Key '" + keyToSearch + "' not found in the map.");
        }

        // 3. Removing an element by key
        String keyToRemove = "apple";
        if (map.containsKey(keyToRemove)) {
            map.remove(keyToRemove);
            System.out.println("Removed key '" + keyToRemove + "' from the map.");
        } else {
            System.out.println("Key '" + keyToRemove + "' not found in the map.");
        }

        // Display the HashMap after removal
        System.out.println("HashMap after removing elements: " + map);
    }
}
