package binary_search;

import dfs.TreeNode;

//https://leetcode.com/problems/count-complete-tree-nodes/?envType=problem-list-v2&envId=binary-search
public class CountCompleteTreeNodes {
	 public int countNodes(TreeNode root) {
	        if(root == null)
	            return 0;
	        int leftDepth = findDepth(root.left);
	        int rightDepth = findDepth(root.right);

	        if(leftDepth == rightDepth){
	            return (1 << leftDepth) + countNodes(root.right);
	        }else{
	            return (1 << rightDepth) + countNodes(root.left);
	        }
	    }

	    private int findDepth(TreeNode root){
	        if(root == null)
	            return 0;
	        
	        int depth = 0;
	        while(root != null){
	            depth++;
	            root = root.left;
	        }
	        return depth;
	    }
}
