class Solution {
    int count = 0;

    public int countSubstrings(String s) {
        for(int i = 0; i < s.length(); i++) {
            isPalindromic(s, i, i);
            isPalindromic(s, i, i + 1);
        }

        return count;
    }

    private void isPalindromic(String s, int l, int r) {
        if(l < 0 || r >= s.length()) return;

        if(s.charAt(l--) == s.charAt(r++)) {
            count++;
            isPalindromic(s, l, r);
        }
    }
}
