public class LRUCache {
  private HashTable table;
  private LinkedList list;
  private int MaxSize;

  public LRUCache(int MaxSize) {
    this.MaxSize = MaxSize;
    this.table = new HashTable(MaxSize);
    this.list = new LinkedList();
  }

  public int GetOperation(int Key) {
    Node node = table.search(Key);
    if (node == null) {
      return -1;
    } else {
      list.moveToFront(node);
      return node.value;
    }
  }

  public void PutOrUpdate(int key,int value)
    {
     Node existing=table.search(key);
     if(existing!=null)
     {
      existing.value=value;

      list.moveToFront(existing);
      return;
     }
     if(list.size>=MaxSize)
     {
      Node LRU=list.removeLeast();

      table.remove(LRU.key);
     }

     Node newNode=new Node(value,key);
     list.insert(newNode);
     table.insert(key, newNode);

    }
     // Display all cache entries from most recently used to least recently used for debugging purposes
    public void display() {
        list.display();
    }
     public void remove(int key) {
        Node node = table.search(key);

        // Key does not exist --> nothing to remove
        if (node == null) {
            return;
        }

        // Key found --> Remove the node from both the linked list and the hash table
        list.remove(node);
        table.remove(key);
    }
}
