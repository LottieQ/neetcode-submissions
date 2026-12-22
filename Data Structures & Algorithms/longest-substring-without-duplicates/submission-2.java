class Solution {
    public int lengthOfLongestSubstring(String s) {
        if(s == "" || s.length() == 0) return 0;

        int l = 0;
        int ans = 0;
        Set<Character> set = new HashSet<>();

        for(int r = 0; r < s.length(); r++) {
            char curr = s.charAt(r);
            if(!set.add(curr)) {
                while(s.charAt(l) != curr) {
                    set.remove(s.charAt(l));
                    l++;
                }
                l++;
            }else {
                ans = Math.max(ans, r - l + 1);
            }
        }

        return ans;
    }
}
