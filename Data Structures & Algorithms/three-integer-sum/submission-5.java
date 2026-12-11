class Solution {
    public List<List<Integer>> threeSum(int[] nums){
        List<List<Integer>> ans = new ArrayList<>();
        int n = nums.length;
        int l = 0;
        int r = n - 1;
        
        Arrays.sort(nums);
        for(int i = 0 ; i < n - 2 ; i++){
            if(i != 0 && nums[i] == nums[i - 1]) continue;
            l = i + 1;
            r = n - 1;
            while(l < r){
                if((l > i + 1 && nums[l] == nums[l - 1]) || nums[l] + nums[r] < -nums[i]){
                    l++;
                }else if((r < n - 1 && nums[r] == nums[r + 1]) || nums[l] + nums[r] > -nums[i]){
                    r--;
                }else{
                    List<Integer> triple = List.of(nums[i], nums[l], nums[r]);
                    ans.add(triple);
                    l++;
                    r--;
                }
            }
        }

        return ans;
    }
}
