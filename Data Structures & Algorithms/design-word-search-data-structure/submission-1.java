class WordDictionary {
    TrieNode root;

    public WordDictionary() {
        root = new TrieNode();
    }

    public void addWord(String word) {
        TrieNode curr = root;
        for(char c : word.toCharArray()) {
            if(curr.children[c - 'a'] == null) {
                curr.children[c - 'a'] = new TrieNode();
            }

            curr = curr.children[c - 'a'];
        }
        curr.isEnd = true;
    }

    public boolean search(String word) {
        TrieNode curr = root;
        return search(word, 0, curr);
    }

    private boolean search(String word, int idx, TrieNode curr) {
        if(idx == word.length()) return curr.isEnd;

        char c = word.charAt(idx);
        boolean ans = false;

        if(c == '.') {
            for(TrieNode child : curr.children) {
                if(child != null && search(word, idx + 1, child)) {
                    return true;
                };
            }
            return false;

        }else {
            if(curr.children[c - 'a'] == null) {
                return false;
            }
            curr = curr.children[c - 'a'];
            idx++;
        }

        return search(word, idx, curr);
    }

    class TrieNode {
        TrieNode[] children = new TrieNode[26];
        boolean isEnd;
    }
}
