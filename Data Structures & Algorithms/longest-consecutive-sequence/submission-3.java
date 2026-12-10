class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> set = new HashSet<>();
        int maxLen = 0;

        for(int num : nums){
            set.add(num);
        }
        
        for(int num: nums){
            if(set.contains(num - 1)) continue;
            int currLen = 0;
            while(set.contains(num)){
                currLen++;
                num++;
            }

            maxLen = Math.max(currLen, maxLen);
        }

        return maxLen;
    }
}
