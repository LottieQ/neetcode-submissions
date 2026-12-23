class Solution {
    public int characterReplacement(String s, int k) {
        int l = 0, r = 0;
        int currMax = 0, max = 0;
        Map<Character, Integer> count = new HashMap<>();

        while(r < s.length()) {
            char c = s.charAt(r);
            count.put(c, count.getOrDefault(c, 0) + 1);

            currMax = Math.max(currMax, count.get(c));
            if(r - l + 1 - currMax > k) {
                count.put(s.charAt(l), count.get(s.charAt(l)) - 1);
                l++;
            }

            max = Math.max(max, r - l + 1);
            r++;
        }

        return max;
    }
}
