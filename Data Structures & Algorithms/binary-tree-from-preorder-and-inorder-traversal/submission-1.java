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
    int preOrderIdx;
    Map<Integer, Integer> map;

    public TreeNode buildTree(int[] preorder, int[] inorder) {
        preOrderIdx = 0;
        map = new HashMap<>();

        for(int i = 0; i < inorder.length; i++) {
            map.put(inorder[i], i);
        }

        return build(preorder, 0, inorder.length - 1);
    }

    private TreeNode build(int[] preorder, int left, int right) {
        int val = preorder[preOrderIdx++];
        TreeNode root = new TreeNode(val);

        int mid = map.get(val);
        if(mid - 1 >= left) {
            root.left = build(preorder, left, mid - 1);
        }

        if(mid + 1 <= right) {
            root.right = build(preorder, mid + 1, right);
        }
    

        return root;
    }
}
