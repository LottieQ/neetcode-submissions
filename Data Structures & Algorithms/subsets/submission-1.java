class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();

        backtrack(ans, nums, 0, new ArrayList<>());
        return ans;
    }

    private void backtrack(List<List<Integer>> ans, int[] nums, int idx, List<Integer> curr) {
        ans.add(new ArrayList<>(curr));

        for(int i = idx; i < nums.length; i++) {
            curr.add(nums[i]);
            backtrack(ans, nums, i + 1, curr);
            curr.removeLast();
        }
    }
}
