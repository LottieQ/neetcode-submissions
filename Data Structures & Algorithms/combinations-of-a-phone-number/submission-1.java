class Solution {
    String[] map = new String[10];
    List<String> ans = new ArrayList<>();

    public List<String> letterCombinations(String digits) {
        if(digits.length() == 0) return new ArrayList<>();
        
        map[2] = "abc";
        map[3] = "def";
        map[4] = "ghi";
        map[5] = "jkl";
        map[6] = "mno";
        map[7] = "pqrs";
        map[8] = "tuv";
        map[9] = "wxyz";

        backtrack(digits, 0, new StringBuilder());
        return ans;
    }

    private void backtrack(String digits, int idx, StringBuilder sb) {
        if(idx == digits.length()) {
            ans.add(sb.toString());
            return;
        }

        for(char c : map[digits.charAt(idx) - '0'].toCharArray()) {
            sb.append(c);
            backtrack(digits, idx + 1, sb);
            sb.deleteCharAt(sb.length() - 1);
        }
    }
}


