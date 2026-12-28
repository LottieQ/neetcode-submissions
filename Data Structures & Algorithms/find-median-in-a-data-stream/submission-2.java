class MedianFinder {

    PriorityQueue<Integer> minHeap;
    PriorityQueue<Integer> maxHeap;

    public MedianFinder() {
        minHeap = new PriorityQueue<>(); // larger than median
        maxHeap = new PriorityQueue<>(Collections.reverseOrder()); // smaller than median
    }
    
    public void addNum(int num) {
        if(maxHeap.isEmpty() || num <= maxHeap.peek()) {
            maxHeap.offer(num);
        }else {
            minHeap.offer(num);
        }

        balance(minHeap, maxHeap);
    }

    private void balance(PriorityQueue<Integer> minHeap, PriorityQueue<Integer> maxHeap) {
        int diff = maxHeap.size() - minHeap.size();

        if(diff > 1) {
            minHeap.offer(maxHeap.poll());
        }else if(diff < 0) {
            maxHeap.offer(minHeap.poll());
        }
    }
    
    public double findMedian() {
        return (maxHeap.size() + minHeap.size()) % 2 == 0 ? (maxHeap.peek() + minHeap.peek()) / 2.0 : (double) maxHeap.peek();
    }
}
