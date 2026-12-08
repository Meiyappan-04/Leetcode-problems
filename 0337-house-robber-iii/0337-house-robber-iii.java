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
    private Map<TreeNode, Integer> dp = new HashMap<>();

    private int rec(TreeNode root) {
        if (root == null) {
            return 0;
        }
        if (dp.containsKey(root)) {
            return dp.get(root);
        }

        int take = root.val;
        if (root.left != null) {
            take += rec(root.left.left) + rec(root.left.right);
        }
        if (root.right != null) {
            take += rec(root.right.left) + rec(root.right.right);
        }

        int skip = 0;
        if (root.left != null) {
            skip += rec(root.left);
        }
        if (root.right != null) {
            skip += rec(root.right);
        }

        int result = Math.max(skip, take);
        dp.put(root, result);
        return result;
    }

    public int rob(TreeNode root) {
        return rec(root);
    }
}