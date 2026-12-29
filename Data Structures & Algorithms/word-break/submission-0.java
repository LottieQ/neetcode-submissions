class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {
        Set<String> set = new HashSet<>();
        int n = s.length();
        
        for(String word : wordDict) {
            set.add(word);
        }

        boolean[] dp = new boolean[n + 1];
        dp[0] = true;

        for(int j = 1; j <= n; j++) {
            for(int i = 1; i <= j; i++) {
                dp[j] = dp[j] || (set.contains(s.substring(i - 1, j)) && dp[i - 1]);
            }
        }

        return dp[n];
    }
}
