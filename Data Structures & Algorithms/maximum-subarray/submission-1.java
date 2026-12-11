class Solution {
    public int maxSubArray(int[] nums) {
        int currMax = 0;
        int max = Integer.MIN_VALUE;
        int j = 0;

        while(j < nums.length){
            while(currMax >= 0 && j < nums.length){
                currMax += nums[j];
                max = Math.max(max, currMax);
                j++;
            }
            currMax = 0;
        }
        return max;
    }
}
