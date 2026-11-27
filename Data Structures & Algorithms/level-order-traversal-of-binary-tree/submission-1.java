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
       List<List<Integer>> list = new ArrayList<>();
    	Queue<TreeNode> q = new LinkedList<>();
    	
    	if(root == null) {
    		return list;
    	}
    	
    	q.add(root);
    	
    	while(!q.isEmpty()) {
    		List<Integer> list1 = new ArrayList<>();
    		int levelSize = q.size();
    		for(int i=0;i<levelSize;i++) {
    			TreeNode temp = q.poll();
    			list1.add(temp.val);
    			if(temp.left!=null) {
    				q.add(temp.left);
    			}
    			
    			if(temp.right != null) {
    				q.add(temp.right);
    			}
    		}
    		list.add(list1);
    	}
    	
    	return list;

    }
}
