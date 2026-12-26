/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

public class Codec {

    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
        StringBuilder sb = new StringBuilder();
        build(root, sb);

        return sb.toString();
    }

    private void build(TreeNode root, StringBuilder sb) {
        if(root == null) {
            sb.append('#');
            sb.append(',');
            return;
        }

        sb.append(root.val);
        sb.append(',');

        build(root.left, sb);
        build(root.right, sb);

    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        l = 0;
        return build(data);
        
    }

    int l;

    private TreeNode build(String data) {
        if(l >= data.length()) return null;

        int r = data.indexOf(',', l);
        String sub = data.substring(l, r);
        
        l = r + 1;
        if(sub.equals("#")) {
            return null;
        }

        int val = Integer.parseInt(sub);
        TreeNode curr = new TreeNode(val);

        curr.left = build(data);
        curr.right = build(data);

        return curr;
    }
}
