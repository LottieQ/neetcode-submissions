class PrefixTree {

    Node root;

    public PrefixTree() {
        root = new Node();
    }

    public void insert(String word) {
        Node curr = root;
        for(int i = 0; i < word.length(); i++) {
            char c = word.charAt(i);
            if(curr.children[c - 'a'] == null) {
                curr.children[c - 'a'] = new Node();
            } 
            if(i == word.length() - 1) {
                curr.isEnd = true;
            }

            curr = curr.children[c - 'a'];
        }

    }

    public boolean search(String word) {
        Node curr = root;
        for(int i = 0; i < word.length(); i++) {
            char c = word.charAt(i);
            if(
                curr.children[c - 'a'] == null || 
                (i == word.length() - 1 && !curr.isEnd)
            ) {
                return false;
            }
            curr = curr.children[c - 'a'];
        }

        return true;
    }

    public boolean startsWith(String prefix) {
        Node curr = root;
        for(int i = 0; i < prefix.length(); i++) {
            char c = prefix.charAt(i);
            if(curr.children[c - 'a'] == null) {
                return false;
            }
            curr = curr.children[c - 'a'];
        }

        return true;
    }

    class Node {
        Node[] children = new Node[26];
        boolean isEnd = false;
    }
}
