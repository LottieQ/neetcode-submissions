class Solution {
    public int largestRectangleArea(int[] heights) {
        // stores index;
        Deque<Integer> stack = new ArrayDeque<>();
        int max = 0;

        for(int i = 0; i <= heights.length; i++) {
            int next = i == heights.length ? 0 : heights[i];

            while(!stack.isEmpty() && next < heights[stack.peek()]) {
                int currHeight = heights[stack.pop()];
                int prevIdx = stack.isEmpty() ? -1 : stack.peek();

                int currArea = (i - prevIdx - 1) * currHeight;
                max = Math.max(max, currArea);
            }

            stack.push(i);
        }

        return max;
    }
}
