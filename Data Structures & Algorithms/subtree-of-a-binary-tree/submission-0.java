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

    String preOrderTravelsal(TreeNode root){
        if(root == null){
            return "null";
        }

        StringBuilder sb = new StringBuilder("^");
        sb.append(root.val);
        sb.append(preOrderTravelsal(root.left));
        sb.append(preOrderTravelsal(root.right));

        return sb.toString();

    }    
    public boolean isSubtree(TreeNode root, TreeNode subRoot) {
       if (subRoot == null) return true;
        if (root == null) return false;
        
        String tree = preOrderTravelsal(root);
        String subTree = preOrderTravelsal(subRoot);
        
        return tree.contains(subTree);
    }
}
