package bfs;

import java.util.LinkedList;
import java.util.Queue;

import dfs.TreeNode;

// https://leetcode.com/problems/check-completeness-of-a-binary-tree/description/?envType=problem-list-v2&envId=breadth-first-search
public class CheckCompletenessOfBinaryTree {
	public boolean isCompleteTree(TreeNode root) {
        Queue<TreeNode> que = new LinkedList<>();
        que.add(root);
        boolean nullFound = false;
        while(!que.isEmpty()){
            TreeNode top = que.poll();

            if((top.left == null && top.right != null) || (nullFound && top.left != null))
                return false;
            
            if(top.left != null)
                que.add(top.left);
            if(top.right != null)
                que.add(top.right);
            else
                nullFound = true;
        }

        return true;
    }
}
