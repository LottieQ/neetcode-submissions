class Solution {
    List<List<Integer>> ans = new ArrayList<>();

    public List<List<Integer>> combinationSum(int[] nums, int target) {
        backtrack(nums, 0, new ArrayList<>(), 0, target);
        return ans;
    }

    private void backtrack(int[] nums, int idx, List<Integer> curr, int currSum, int target) {
        if(currSum > target) return;
        
        if(currSum == target) {
            ans.add(new ArrayList<>(curr));
            return;
        }

        for(int i = idx; i < nums.length; i++) {
            if(nums[i] > target - currSum) continue;

            curr.add(nums[i]);
            backtrack(nums, i, curr, currSum + nums[i], target);
            curr.removeLast();
        }
    }
}
