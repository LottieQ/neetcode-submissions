class LRUCache {
    int capacity;
    int size;
    Node head;
    Node tail;
    Map<Integer, Node> map;

    public LRUCache(int capacity) {
        this.capacity = capacity;
        map = new HashMap<>();
        size = 0;
        
        head = new Node(-1, -1);
        tail = new Node(-1, -1);
        head.next = tail;
        tail.prev = head;
    }
    
    public int get(int key) {
        if(!map.containsKey(key)) {
            return -1;
        }

        Node curr = map.get(key);
        remove(curr);
        addToLast(curr);
        return curr.val;
    }
    
    public void put(int key, int value) {
        if(map.containsKey(key)) {
            remove(map.get(key));
        }else {
            size++;
        }

        Node curr = new Node(key, value);
        map.put(key, curr);
        addToLast(curr);

        if(size > capacity) {
            Node temp = removeFirst();
            map.remove(temp.key);
            size--;
        }
    }

    private void remove(Node node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
        node.next = null;
        node.prev = null;
    }

    private void addToLast(Node node) {
        Node temp = tail.prev;
        temp.next = node;
        node.prev = temp;
        tail.prev = node;
        node.next = tail;
    }

    private Node removeFirst() {
        Node temp = head.next;
        temp.next.prev = head;
        head.next = temp.next; 
        temp.prev = null;
        temp.next = null;

        return temp;
    }


    private class Node {
        private int key;
        private int val;
        private Node prev;
        private Node next;

        Node(int key, int val) {
            this.key = key;
            this.val = val;
        }
    }
}
