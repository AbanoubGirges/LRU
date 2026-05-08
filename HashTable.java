
/*
 * A hash table implemented from scratch using quadratic probing for collision handling.
 * Stores Node objects directly, enabling O(1) average-case operations.
 * Quadratic probing formula: index = (hash(key) + i^2) % size, where i = 0, 1, 2, ...
 */
public class HashTable {

    private Node[] table;        // Array to store nodes using quadratic probing
    private int size;            // Size of the hash table
    private int count;           // Number of entries currently in the table

    // Constructor to initialize hash table with the specified size
    public HashTable(int size) {
        this.size = size;
        this.count = 0;
        table = new Node[size];
    }

    // Hash function to convert a key into an index within the bounds of the hash table array
    private int hash(int key) {
        /*
         * Use the absolute value of the key to handle negative keys
         * and the modulo operator to stay within the table array's bounds [0, size)
         */
        return Math.abs(key) % size;
    }

    /*
     * Inserts a node into the hash table using quadratic probing.
     * If the key already exists --> its value is updated in place.
     * Otherwise, finds the first empty slot using quadratic probing and inserts the node there.
     */
    public void insert(int key, Node value) {
        int index = hash(key);
        int i = 0;

        // Quadratic probing: probe at index + i^2 until we find an empty slot or existing key
        while (i < size) {
            int probeIndex = (index + (i * i)) % size;

            // Empty slot found --> insert node here
            if (table[probeIndex] == null) {
                table[probeIndex] = value;
                count++;
                return;
            }

            // Key already exists --> update the value in place
            if (table[probeIndex].key == key) {
                table[probeIndex].value = value.value;
                return;
            }

            i++;
        }

        // Table is full (should not happen with proper load factor management)
        System.out.println("Hash table is full. Unable to insert key: " + key);
    }

    /*
     * Searches for a key and returns its associated node.
     * Uses quadratic probing to traverse the table until the key is found or an empty slot is reached.
     */
    public Node search(int key) {
        int index = hash(key);
        int i = 0;

        // Quadratic probing: probe at index + i^2 until we find the key or an empty slot
        while (i < size) {
            int probeIndex = (index + (i * i)) % size;

            // Empty slot reached --> key does not exist
            if (table[probeIndex] == null) {
                return null;
            }

            // Found the key --> return its node
            if (table[probeIndex].key == key) {
                return table[probeIndex];
            }

            i++;
        }

        // Key not found
        return null;
    }

    /*
     * Removes the mapping for the given key from the hash table.
     * Uses quadratic probing to locate the key, then nullifies the slot.
     * Called during both manual removal and eviction to keep the hash table in sync with the doubly linked list.
     * Does nothing if the key does not exist.
     */
    public void remove(int key) {
        int index = hash(key);
        int i = 0;

        // Quadratic probing: probe at index + i^2 until we find the key or an empty slot
        while (i < size) {
            int probeIndex = (index + (i * i)) % size;

            // Empty slot reached --> key does not exist
            if (table[probeIndex] == null) {
                return;
            }

            // Found the key --> remove it
            if (table[probeIndex].key == key) {
                table[probeIndex] = null;
                count--;
                return;
            }

            i++;
        }

        // Key not found
    }

    // Returns the current number of entries in the hash table
    public int getCount() {
        return count;
    }
}
