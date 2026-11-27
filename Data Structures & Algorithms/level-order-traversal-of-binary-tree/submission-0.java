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
    public List<List<Integer>> levelOrder(TreeNode root) {
        // Queue<TreeNode> q = new LinkedList<>();
        // List<List<Integer>> list = new ArrayList<>();

        // if(root == null){
        //     return null;
        // }
        // q.offer(root);

        // while(!q.isEmpty()){
        //     List<Integer> list1 = new ArrayList<>();

        //     for(int i=0;i<q.size();i++){
        //         TreeNode temp = q.poll();
        //         list1.add(temp.val);
        //         if(temp.left != null){
        //             q.offer(temp.left);
        //         }
        //         if(temp.right != null){
        //             q.offer(temp.right);
        //         }
        //     }
        //     list.add(list1);
        // }
        // return list

        List<List<Integer>> result = new ArrayList<>();
        
        // Base case: empty tree
        if (root == null) {
            return result;
        }
        
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);
        
        while (!queue.isEmpty()) {
            int levelSize = queue.size();
            List<Integer> currentLevel = new ArrayList<>();
            
            // Process all nodes at the current level
            for (int i = 0; i < levelSize; i++) {
                TreeNode node = queue.poll();
                currentLevel.add(node.val);
                
                // Add children for the next level
                if (node.left != null) {
                    queue.offer(node.left);
                }
                if (node.right != null) {
                    queue.offer(node.right);
                }
            }
            
            result.add(currentLevel);
        }
        
        return result;


    }
}
