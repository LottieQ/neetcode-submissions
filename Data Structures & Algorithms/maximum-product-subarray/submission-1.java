class Solution {
    public int maxProduct(int[] nums) {
        int max = Integer.MIN_VALUE;
        int currMax = 1, currMin = 1;

        for(int num : nums) {
            int nextMax = Math.max(num, Math.max(currMax * num, currMin * num));
            int nextMin = Math.min(num, Math.min(currMax * num, currMin * num));
            currMax = nextMax;
            currMin = nextMin;
            max = Math.max(max, currMax);
        }

        return max;
    }
}
