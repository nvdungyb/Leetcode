package pratice.dfs;

import java.util.PriorityQueue;
import java.util.Queue;

// https://leetcode.com/problems/smallest-string-starting-from-leaf/?envType=problem-list-v2&envId=depth-first-search
public class SmallestStringFromLeaf {
	public String dfs(TreeNode root, String str) {
		String res = (char) (root.val + 'a') + str;

		if (isLeaf(root))
			return res;

		String left = null;
		if (root.left != null)
			left = dfs(root.left, res);
		String right = null;
		if (root.right != null)
			right = dfs(root.right, res);

		if (left == null || right == null)
			return left == null ? right : left;

		return left.compareTo(right) < 0 ? left : right;
	}

	public boolean isLeaf(TreeNode node) {
		return node.left == null && node.right == null;
	}
	
	
	// c2
	public String smallestFromLeaf(TreeNode root) {
        Queue<String> que = new PriorityQueue<>();
        dfs(root, que, "");

        return que.poll();
    }
    
     public void dfs(TreeNode root, Queue<String> que, String str){
        String res = (char) (root.val + 'a') + str;

        if(isLeaf(root))
            que.add(res);

        if(root.left != null)
            dfs(root.left, que, res);
        if(root.right != null)
            dfs(root.right, que, res);
    }
}
