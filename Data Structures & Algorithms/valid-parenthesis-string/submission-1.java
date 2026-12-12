class Solution {
    public boolean checkValidString(String s) {
        // min represents the minimum possible number of unmatched opening parentheses; max represents the maximum possible number.

        int max = 0, min = 0;

        for(char c: s.toCharArray()) {
            if(c == '(') {
                max++;
                min++;
            }else {
                if(c == ')' && max == 0) {
                    return false;
                }else{
                    min = Math.max(0, min - 1);
                    max = c == ')' ? max - 1 : max + 1; 
                }
            }
        }

        return min == 0;
    }
}
