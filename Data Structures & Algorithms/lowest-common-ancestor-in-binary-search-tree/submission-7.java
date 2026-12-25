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

        if(p.val > q.val) return lowestCommonAncestor(root, q, p);

        while(root != null) {
            if(root.val <= q.val && root.val >= p.val) {
                return root;
            }else if(root.val > q.val) {
                root = root.left;
            }else {
                root = root.right;
            }
        }

        return null;
    }
}
