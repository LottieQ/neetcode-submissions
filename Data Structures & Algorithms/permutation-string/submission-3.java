class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if(s1.length() > s2.length()) return false;

        int[] count = new int[26];
        int len1 = s1.length();
        int l = 0, r = 0;
        int num = 0; // the number of the letters that match between s12

        for(char c : s1.toCharArray()) {
            if(count[c - 'a'] == 0) {
                num--;
            }
            count[c - 'a']--;
        }

        // -1 -> 0: num++
        // 0 -> -1: num--
        
        while(r < s2.length()) {
            char prev = s2.charAt(l);
            char next = s2.charAt(r);

            count[next - 'a']++;
            if(count[next - 'a'] == 0) {
                num++;
            }

            if(r >= len1) {
                if(count[prev - 'a'] == 0) {
                    num--;
                }
                count[prev - 'a']--;

                l++; 
            }
            r++;
            if(num == 0) return true;
        }

        return false;
    }
}
