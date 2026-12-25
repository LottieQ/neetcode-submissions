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
    int diameter;
    public int diameterOfBinaryTree(TreeNode root) {
        diameter = 0;

        if(root == null) return 0;

        return Math.max(findDiameter(root.left) + findDiameter(root.right), diameter);

    }

    private int findDiameter(TreeNode node) {
        if(node == null) return 0;

        int left = findDiameter(node.left);
        int right = findDiameter(node.right);

        diameter = Math.max(diameter, left + right);
        
        return Math.max(left, right) + 1;
    }
}
