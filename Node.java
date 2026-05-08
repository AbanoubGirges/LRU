
public class Node {

    /*
 * Represents a single cache entry in the LRU Cache system.
 * Each node stores a key-value pair and maintains bidirectional
 * links to support O(1) insertion and removal in the doubly linked list.
     */
    int key;     // Used by the hash table to locate this node in O(1) time
    int value;   //The cached data associated with the key
    Node next;   // Link to the less recently used neighbor (towards the tail of the list)
    Node prev;   // Link to the more recently used neighbor (towards the head of the list)

    public Node(int value, int key) {
        this.value = value;
        this.key = key;
        next = null;
        prev = null;
    }

}
