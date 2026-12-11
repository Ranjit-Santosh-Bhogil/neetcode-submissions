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

    int maxSum = Integer.MIN_VALUE;

    public int maxPathSum(TreeNode root) {
        dfs(root);
        return maxSum;
    }

    public int dfs(TreeNode root) {

        // Base case
        if (root == null) {
            return 0;
        }

        // Get maximum contribution from left and right
        int left = Math.max(0, dfs(root.left));
        int right = Math.max(0, dfs(root.right));

        // Maximum path passing through current node
        int currentPath = root.val + left + right;

        // Update global maximum
        maxSum = Math.max(maxSum, currentPath);

        // Return only one side to parent this is important 
        return root.val + Math.max(left, right);
    }
}

