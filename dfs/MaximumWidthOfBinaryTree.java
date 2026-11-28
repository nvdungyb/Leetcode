package dfs;

import java.util.HashMap;
import java.util.Map;

public class MaximumWidthOfBinaryTree {
	/*
    	1. Nhận định, tại level k thì số node tại level đó là 2^k
    	2. Width của level thứ k, là khoảng cách node ngoài cùng bên phải và trái.
    	3. Làm sao tìm được vị trí của các node ngoài cùng ở mỗi level. Nếu tìm được thì bài toán solved.
    */
	public int widthOfBinaryTree(TreeNode root) {
        if(root == null)
            return 0;

        int height = findHeight(root);
        int result = 1;
        for(int i = 1; i < height; i++){
            int leftIdx = leftLevelIdx(root, 0, i);
            int rightIdx = rightLevelIdx(root, 0, i);

            result = Integer.max(result, rightIdx - leftIdx + 1);
        }

        return result;
    }

    public int leftLevelIdx(TreeNode root, int idx, int h){
        if(root == null)
            return -1;

        if(h == 0)
            return idx;
        
        int levelIdx = leftLevelIdx(root.left, idx * 2 + 1, h - 1);
        if(levelIdx != -1)
            return levelIdx;
        return leftLevelIdx(root.right, idx * 2 + 2, h - 1);
    }

     public int rightLevelIdx(TreeNode root, int idx, int h){
        if(root == null)
            return -1;
        
        if(h == 0)
            return idx;
        
        int levelIdx = rightLevelIdx(root.right, idx * 2 + 2, h - 1);
        if(levelIdx != -1)
            return levelIdx;
        return rightLevelIdx(root.left, idx * 2 + 1, h - 1);
    }

    private int findHeight(TreeNode root){
        if(root == null)
            return 0;

        return Integer.max(findHeight(root.left), findHeight(root.right)) + 1;
    }
    
    
    //c2: smarter version 
    public int widthOfBinaryTree_optimized(TreeNode root) {
        Map<Integer, Integer> leftMostIdx = new HashMap<>();
        int[] result = new int[]{1};
        dfs(root, result, leftMostIdx, 1, 0);

        return result[0];
    }

    public void dfs(TreeNode root, int[] result, Map<Integer, Integer> leftMostIdx, int level, int idx){
        if(root == null)
            return;

        leftMostIdx.putIfAbsent(level, idx);
        int width = idx - leftMostIdx.get(level) + 1;
        result[0] = Math.max(result[0], width);

        dfs(root.left, result, leftMostIdx, level + 1, idx * 2 + 1);
        dfs(root.right, result, leftMostIdx, level + 1, idx * 2 + 2);
    }
}
