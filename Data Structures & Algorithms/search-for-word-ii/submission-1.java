class Solution {
    List<String> ans;
    
    public List<String> findWords(char[][] board, String[] words) {
        TrieNode root = new TrieNode();
        ans = new ArrayList<>();
        
        for(String str : words) {
            TrieNode curr = root;
            for(char c : str.toCharArray()) {
                if(curr.children[c - 'a'] == null) {
                    curr.children[c - 'a'] = new TrieNode();
                }
                curr = curr.children[c - 'a'];
            }
            curr.isEnd = true;
        }

        for(int i = 0; i < board.length; i++) {
            for(int j = 0; j < board[0].length; j++) {
                findWords(board, i, j, new StringBuilder(), root);
            }
        }

        return ans;
    }

    private void findWords(char[][] board, int row, int col, StringBuilder sb, TrieNode curr) {
        if(
            row < 0 || 
            row >= board.length ||
            col < 0 || 
            col >= board[0].length ||
            board[row][col] == '.'
        ) return;

        char c = board[row][col];
        curr = curr.children[c - 'a'];

        if(curr == null) return;

        sb.append(c);
        board[row][col] = '.';

        if(curr.isEnd) {
            ans.add(sb.toString());
            curr.isEnd = false;
        }

        findWords(board, row + 1, col, sb, curr);
        findWords(board, row - 1, col, sb, curr);
        findWords(board, row, col + 1, sb, curr);
        findWords(board, row, col - 1, sb, curr);

        board[row][col] = c;
        sb.deleteCharAt(sb.length() - 1);

    }

    class TrieNode {
        TrieNode[] children = new TrieNode[26];
        boolean isEnd;
    }
}
