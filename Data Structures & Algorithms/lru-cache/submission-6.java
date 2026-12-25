class LRUCache {
    int capacity;
    int size;
    Deque<Integer> deque;
    Map<Integer, Integer> map;

    public LRUCache(int capacity) {
        this.capacity = capacity;
        size = 0;
        deque = new ArrayDeque<>();
        map = new HashMap<>();
    }
    
    public int get(int key) {
        if(!map.containsKey(key)) return -1;

        deque.remove(key);
        deque.offerLast(key);
        return map.get(key);
    }
    
    public void put(int key, int value) {
        if(!deque.remove(key)) {
            size++;
        }
        deque.offerLast(key);
        map.put(key, value);

        if(size > capacity) {
            map.remove(deque.pollFirst());
            size--;
        }
    }
}
