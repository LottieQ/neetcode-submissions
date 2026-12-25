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
    public int goodNodes(TreeNode root) {
        return findGood(root, Integer.MIN_VALUE);
    }

    private int findGood(TreeNode node, int max) {
        // max is the maximum val along the path;
        if(node == null) return 0;

        int count = (node.val >= max) ? 1 : 0;
        max = Math.max(node.val, max);

        return count + findGood(node.left, max) + findGood(node.right, max);
        
    }
}
