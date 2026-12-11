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

public class Codec {
    int index = 0;

    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
        List<String> list = new ArrayList<>();
        preorder(root,list);

        return String.join(",",list);
    }

    public void preorder(TreeNode root,List<String>list){
        if(root==null){
            list.add("null");
            return;
        }

        list.add(String.valueOf(root.val));
        preorder(root.left,list);
        preorder(root.right,list);
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {

        String[] arr = data.split(",");

        return build(arr);
    }

    public TreeNode build(String arr[]){
        
        if(arr[index].equals("null")){
            index++;
            return null;
        }

        TreeNode root = new TreeNode(
            Integer.parseInt(arr[index])
        );
        index++;

        
        root.left = build(arr);
        root.right = build(arr);

        return root;
    }

}
