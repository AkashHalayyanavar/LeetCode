class Node {
    Node left;
    Node right;

    int key;
    int value;

    Node(int key, int value) {
        this.key = key;
        this.value = value;
    }
}


class LRUCache {

    // Key to reference Node
    Map<Integer, Node> mp = new HashMap<>();
    int capacity;
    Node head;
    Node tail;
    int size;

    public LRUCache(int capacity) {
        this.capacity = capacity;
        this.head = null;
        this.tail = null;
        this.size=0;
    }

    // move the given node to the head
    void moveToHead(Node node) {

        // given node is already at the head position
        if (node == head)
            return;

        node.left.right = node.right;

        if (node == tail) {
            tail = tail.left;
        } else {
            node.right.left = node.left;
        }   
        
        node.right = head;
        node.left = null;
        head.left = node;

        head = node;
    }

    // addition always happen to the head of the Doubly Linked List
    void add(Node node) {

        if (size > 0) {
            node.right = head;
            head.left = node;
        }
        head = node;
        if (size == 0)
            tail = head;

        mp.put(node.key, node);
        size++;
    }


    // deletion always happen from tail of the Doubly Linked List
    void remove() {
        // deletion cannot be performed
        if (size == 0) 
            return;

        mp.remove(tail.key);
        size--;

        if (tail == head) {
            tail = null;
            head = null;
        } else{
            tail.left.right = null;
            tail = tail.left;
        }
    }
    
    public int get(int key) {

        // if key doesn't exist return -1
        if (!mp.containsKey(key))
            return -1;

        Node node = mp.get(key);
        moveToHead(node);

        return node.value;
    }
    
    public void put(int key, int value) {
        
        // case1: cache already contains the key (Update the value)
        if (mp.containsKey(key)) {
            Node node = mp.get(key);
            node.value = value;

            moveToHead(node);
            return;
        }

        // case2: cache doesn't conatin the key, add the (key, value) pair
        // if cache is full remove least recently used pair
        if (size == capacity)
            remove();
        
        Node node = new Node(key, value);
        add(node);
    }
}

/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */