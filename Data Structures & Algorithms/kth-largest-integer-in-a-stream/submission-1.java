class KthLargest {
    int limit;
    PriorityQueue<Integer> pq;

    public KthLargest(int k, int[] nums) {
        pq = new PriorityQueue<>();
        limit = k;

        for(int num: nums) {
            pq.offer(num);
            if(pq.size() > limit) {
                pq.poll();
            }
        }
    }
    
    public int add(int val) {
        pq.offer(val);
        if(pq.size() > limit) {
            pq.poll();
        }

        return pq.peek();
    }
}
