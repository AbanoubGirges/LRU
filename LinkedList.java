
public class LinkedList {

    Node head;   // Most recently used item (the first node of the LL)
    Node tail;   // Least recently used item (the last node of the LL)
    int size;    // Tracks the number of nodes currently in the list

    public LinkedList() {
        head = null;
        tail = null;
        size = 0;
    }


    /*
     * Inserts a node at the front of the list --> most recently used.
     * Handles both the empty list case and the general case.
     */
    public void insert(Node node) {
        // Reset the node's pointers before insertion (to avoid bugs from connecting it to other nodes accidentally)
        node.prev = null;
        node.next = null;

        if (head == null) {
            // Empty list: the new node is both the head and tail
            head = node;
            tail = node;

        } else {
            // General case: attach the new node before the current head
            node.next = head;
            head.prev = node;
            head = node;
        }
        size++;
    }


    /*
     * Removes a given node from its current position in the list.
     * Handles removal from the head, tail, or middle of the list.
     */
    public void remove(Node node) {
        if (node == null) {
            return;
        }

        if (node == head) {
            // Removing the head: advance head to the next node
            head = head.next;
            if (head != null) {
                head.prev = null;
            } else {
                // List is now empty
                tail = null;
            }
        } else if (node == tail) {
            // Removing the tail: move tail back to the previous node
            tail = tail.prev;
            if (tail != null) {
                tail.next = null;
            } else {
                // List is now empty
                head = null;
            }
        } else {
            // Removing a middle node: bypass it by linking its nieghbors together
            node.prev.next = node.next;
            node.next.prev = node.prev;
        }

        // Detach the removed node from the list to prevent unintended references and potential memory leaks
        node.next = null;
        node.prev = null;

        size--;
    }


    /*
     * Moves a node to the front of the list --> most recently used.
     * called on every cache hit (get or put of an existing key).
     * Steps:
     *   1. Disconnect the node from its current position
     *   2. Update the tail pointer if the node was the tail
     *   3. Re-insert the node at the front
     */
    public void moveToFront(Node node) {
        // Node is already at the front --> nothing to do
        if (node == head) {
            return;
        }

        // Step 1: Disconnect the node from its current position
        if (node.prev != null) {
            node.prev.next = node.next;   // Link predecessor back to successor
        }
        if (node.next != null) {
            node.next.prev = node.prev;  // Link successor back to predecessor --> bypass the node being moved
        }

        // Step 2: If the node was the tail: predecessor --> tail
        if (node == tail) {
            tail = node.prev;
            if (tail != null) {
                tail.next = null; // New tail has no successor
            }
        }

        // Step 3: Re-insert the node at the front
        node.prev = null;  // New head has no predecessor
        node.next = head;
        if (head != null) {
            head.prev = node;  // Old head points back to new head
        }

        // Update the head pointer to point to the new node
        head = node;

        // Edge case: if the list was empty, the moved node is also the tail
        if (tail == null) {
            tail = node;
        }
    }

    /*
     * Removes and returns the least recently used node (the tail).
     * The caller is responsible for also removing the node's key from
     * the hash table to keep both structures in sync.
     * return the evicted node, or null if the list is empty
     */
    public Node removeLeast() {
        //check if the list is empty
        if (tail == null) {
            System.out.println("Cache is Empty");
            return null;
        }
        Node temp = tail;
        //check if there is only one node in the list --> Clear both pointers
        if (head == tail) {
            head = null;
            tail = null;
        } else {
            //remove the tail and update the tail pointer to the previous node
            tail = temp.prev;
            tail.next = null;
        }

        // Detach the evicted node to prevent stale references
        temp.prev = null;
        temp.next = null;
        size--;

        return temp;
    }


    /*
     * Traverses the list from head to tail and prints each entry,
     * displaying the cache state from most to least recently used.
     */
    public void display() {
        Node current = head;
        System.out.print("Most Rectently Used --> ");
        while (current != null) {
            System.out.print("[" + current.key + ": " + current.value + "] ");
            current = current.next;
        }
        System.out.println(" <-- Least Recently Used");
    }
}
