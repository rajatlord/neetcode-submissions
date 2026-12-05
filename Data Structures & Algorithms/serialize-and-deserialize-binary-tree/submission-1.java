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
    int i = 0;
    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
        if(root == null){
            return "null";
        }
        return root.val +","+ serialize(root.left) + "," +
        serialize(root.right);
        // "1,2,null,null,"
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        String[] arr = data.split(",");
        i = 0;
        return build(arr);
    }

    private TreeNode build(String[] arr){
        String value = arr[i++];
        if(value.equals("null")){
            return null;
        }
        TreeNode root = new TreeNode(Integer.parseInt(value));
        root.left = build(arr);
        root.right = build(arr);
        return root;
    }
}
