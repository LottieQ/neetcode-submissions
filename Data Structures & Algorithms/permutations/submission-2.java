class Solution {
    List<List<Integer>> ans = new ArrayList<>();

    public List<List<Integer>> permute(int[] nums) {
        backtrack(nums, new boolean[nums.length], new ArrayList<>());
        return ans;
    }

    private void backtrack(int[] nums, boolean[] check, List<Integer> curr) {
        if(curr.size() == nums.length) {
            ans.add(new ArrayList<>(curr));
            return;
        }

        for(int i = 0; i < nums.length; i++) {
            if(check[i]) continue;

            check[i] = true;
            curr.add(nums[i]);
            backtrack(nums, check, curr);
            check[i] = false;
            curr.removeLast();
        }
    }
}
