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
    int count;

    public int goodNodes(TreeNode root) {
        count = 0;
        if(root != null) {
            findGood(root, root.val);
        }

        return count;
    }

    private void findGood(TreeNode node, int max) {
        // max is the maximum val along the path;
        if(node == null) return;

        if(node.val >= max) count++;

        findGood(node.left, Math.max(node.val, max));
        findGood(node.right, Math.max(node.val, max));
        
    }
}
