class Solution {
    List<String> ans = new ArrayList<>();

    public List<String> generateParenthesis(int n) {
        backtrack(n, 0, 0, new StringBuilder());
        return ans;
    }

    private void backtrack(int n, int left, int right, StringBuilder sb) {
        if(sb.length() == 2 * n) {
            ans.add(sb.toString());
            return;
        }

        if(left < n) {
            sb.append('(');
            backtrack(n, left + 1, right, sb);
            sb.deleteCharAt(sb.length() - 1);
        }

        if(left > right) {
            sb.append(')');
            backtrack(n, left, right + 1, sb);
            sb.deleteCharAt(sb.length() - 1);
        }
    }
}
