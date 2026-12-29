class Solution {
    public int numDecodings(String s) {
        // number of valid combination till i;
        int[] dp = new int[s.length()];

        dp[0] = Integer.parseInt(s.substring(0, 1)) == 0 ? 0 : 1;
        if(s.length() == 1) return dp[0];

        if(Integer.parseInt(s.substring(1, 2)) != 0) {
            dp[1] += dp[0];
        }
        if(Integer.parseInt(s.substring(0, 2)) >= 10 && Integer.parseInt(s.substring(0, 2)) <= 26) {
            dp[1]++;
        }
        if(s.length() == 2) return dp[1];

        for(int i = 2; i < s.length(); i++) {
            if(Integer.parseInt(s.substring(i, i + 1)) != 0) {
                dp[i] += dp[i - 1];
            }
            if(Integer.parseInt(s.substring(i - 1, i + 1)) >= 10 && Integer.parseInt(s.substring(i - 1, i + 1)) <= 26) {
                dp[i] += dp[i - 2];
            }
        } 

        return dp[s.length() - 1];
    }
}
