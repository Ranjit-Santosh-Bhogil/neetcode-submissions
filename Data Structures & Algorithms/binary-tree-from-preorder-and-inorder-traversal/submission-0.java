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
    int preidx=0;
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        return build(preorder,inorder,0,inorder.length-1);
    }

    public TreeNode build(int preorder[],int inorder[],int start,int end){
        if(start>end){
            return null;
        }

        int rootval = preorder[preidx++];
        TreeNode root = new TreeNode(rootval);

        int index = start;
        while (inorder[index] != rootval) {
            index++;
        }

        root.left = build(preorder,inorder,start,index-1);
        root.right = build(preorder,inorder,index+1,end);
        return root;
    }
}
