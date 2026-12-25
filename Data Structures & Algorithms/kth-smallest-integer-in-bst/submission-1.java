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

    int ans;
    public int kthSmallest(TreeNode root, int k) {
        ans = -1;
        findKth(root, 0, k);
        return ans;
    }

    private int findKth(TreeNode node, int count, int k) {
        if(node == null) return count;
        count = findKth(node.left, count, k);

        count++;
        if(count == k) {
            ans = node.val;
        }

        count = findKth(node.right, count, k);
        return count;
    }
}
