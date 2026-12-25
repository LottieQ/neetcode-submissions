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

class Solution {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if(p == null) return q;
        if(q == null) return p;

        if(p.val > q.val) return findAncestor(root, q.val, p.val);
        return findAncestor(root, p.val, q.val);
    }

    private TreeNode findAncestor(TreeNode node, int left, int right) {
        if(node == null) return null;

        if(node.val < left) {
            return findAncestor(node.right, left, right);
        }else if(node.val > right) {
            return findAncestor(node.left, left, right);
        }

        return node;
    }
}
