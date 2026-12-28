class Solution {
    List<List<String>> ans = new ArrayList<>();

    public List<List<String>> solveNQueens(int n) {
        Set<Integer> col = new HashSet<>();
        Set<Integer> dia1 = new HashSet<>(); // same (row - col)
        Set<Integer> dia2 = new HashSet<>(); // same (row + col)

        backtrack(n, 0, col, dia1, dia2, new ArrayList<>());
        return ans;
    }

    private void backtrack(
        int n, 
        int r,
        Set<Integer> col, 
        Set<Integer> dia1, 
        Set<Integer> dia2, 
        List<String> curr
    ) {
        if(r == n) {
            ans.add(new ArrayList<>(curr));
            return;
        }

        for(int c = 0; c < n; c++) {
            if(col.contains(c) || dia1.contains(r - c) || dia2.contains(r + c)) {
                continue;
            }

            col.add(c);
            dia1.add(r - c);
            dia2.add(r + c);
            curr.add(buildString(n , c));
            backtrack(n, r + 1, col, dia1, dia2, curr);
            col.remove(c);
            dia1.remove(r - c);
            dia2.remove(r + c);
            curr.removeLast();
        }

    }

    private String buildString(int n, int idx) {
        StringBuilder sb = new StringBuilder();

        for(int i = 0; i < n; i++) {
            if(i == idx) {
                sb.append('Q');
            }else {
                sb.append('.');
            }
        }

        return sb.toString();
    }
}
