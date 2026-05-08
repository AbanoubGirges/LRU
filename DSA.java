
public class DSA {

    public static void main(String[] args) {
        System.out.println("=== LRU Cache with Quadratic Probing Hash Table ===\n");

        // Create an LRU Cache with capacity 3
        LRUCache cache = new LRUCache(3);

        // Test 1: Basic put and get operations
        System.out.println("Test 1: Adding key-value pairs");
        cache.PutOrUpdate(1, 100);
        cache.PutOrUpdate(2, 200);
        cache.PutOrUpdate(3, 300);
        cache.display();

        // Test 2: Access an existing key (should move to front)
        System.out.println("\nTest 2: Getting key 1 (should move to front)");
        int val = cache.GetOperation(1);
        System.out.println("Retrieved value: " + val);
        cache.display();

        // Test 3: Add a new key when cache is full (should evict least recently used)
        System.out.println("\nTest 3: Adding key 4 (cache full, should evict key 2 which is least recently used)");
        cache.PutOrUpdate(4, 400);
        cache.display();

        // Test 4: Verify evicted key is gone
        System.out.println("\nTest 4: Searching for evicted key 2 (should return -1)");
        val = cache.GetOperation(2);
        System.out.println("Retrieved value: " + val);

        // Test 5: More operations to test collision handling with quadratic probing
        System.out.println("\nTest 5: Adding key 5");
        cache.PutOrUpdate(5, 500);
        cache.display();

        System.out.println("\nTest 6: Adding key 6 (should evict key 3)");
        cache.PutOrUpdate(6, 600);
        cache.display();

        // Test 7: Update existing key
        System.out.println("\nTest 7: Updating key 1 with new value 150");
        cache.PutOrUpdate(1, 150);
        cache.display();

        // Test 8: Remove operation
        System.out.println("\nTest 8: Removing key 4");
        cache.remove(4);
        cache.display();

        System.out.println("\n=== Test Complete ===");
    }
}
