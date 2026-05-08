
public class LRUCache {

    private LinkedList list;        // Maintains the usage order of cache entries
    private HashTable hashTable;    // Provides O(1) key-to-node lookup for cache entries
    private int capacity;           // Maximum number of entries the cache can hold

    public LRUCache(int capacity) {
        this.capacity = capacity;
        list = new LinkedList();
        hashTable = new HashTable(capacity * 2); // Use a larger size to reduce collisions
    }

    public int get(int key) {
        Node node = hashTable.search(key);

        // key does not exist in the cache
        if (node == null) {
            return -1;
        }

        // Key found --> Mark as most recently used and return its value
        list.moveToFront(node);
        return node.value;
    }

    public void put(int key, int value) {
        Node node = hashTable.search(key);

        if (node != null) {
            // Key already exists --> Update value and mark as most recently used
            node.value = value;
            list.moveToFront(node);
        } else {
            if (list.size == capacity) {
                // Cache is full --> evict the least recently used entry from both the linked list and the hash table
                Node removed = list.removeLeast();
                hashTable.remove(removed.key);
            }

            // Insert the new node into both the linked list and the hash table simultaneously to keep them in sync
            Node newNode = new Node(value, key);
            list.insert(newNode);
            hashTable.insert(key, newNode);
        }
    }


    /*
 * Removes a specific entry from the cache by key.
 * The node is deleted from both the linked list and the hash table
 * to keep both structures in sync.
 * Does nothing if the key does not exist.
     */
    public void remove(int key) {
        Node node = hashTable.search(key);

        // Key does not exist --> nothing to remove
        if (node == null) {
            return;
        }

        // Key found --> Remove the node from both the linked list and the hash table
        list.remove(node);
        hashTable.remove(key);
    }

    // Display all cache entries from most recently used to least recently used for debugging purposes
    public void display() {
        list.display();
    }
}
