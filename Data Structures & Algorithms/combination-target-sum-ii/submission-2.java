class Solution {
    List<List<Integer>> ans = new ArrayList<>();

    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);

        backtrack(candidates, 0, new ArrayList<>(), target);
        return ans;
    }

    private void backtrack(int[] candidates, int start, List<Integer> curr, int complement) {
        if(complement == 0) {
            ans.add(new ArrayList<>(curr));
            return;
        }

        for(int i = start; i < candidates.length; i++) {
            if(i > start && candidates[i] == candidates[i - 1]) continue;
            if(candidates[i] > complement) break;

            curr.add(candidates[i]);
            backtrack(candidates, i + 1, curr, complement - candidates[i]);
            curr.removeLast();
        }
    }
}

//time: O(n*2^n)
//space: O(n)
