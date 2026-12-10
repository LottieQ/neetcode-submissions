class Solution {
    public int[] productExceptSelf(int[] nums){
        int n = nums.length;
        
        int[] prefix = new int[n + 1];
        int[] suffix = new int[n + 1];
        int[] ans = new int[n];

        prefix[0] = 1;
        suffix[nums.length] = 1;


        for(int i = 0; i < nums.length; i++){
            prefix[i + 1] = prefix[i] * nums[i];
        }

        for(int i = nums.length - 1; i >= 0; i--){
            suffix[i] = suffix[i + 1] * nums[i];
        }

        for(int i = 0 ; i < ans.length ; i++){
            ans[i] = prefix[i] * suffix[i + 1];
        }

        return ans;
    }
}  
