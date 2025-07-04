package pratice.dfs;

// https://leetcode.com/problems/convert-bst-to-greater-tree/?envType=problem-list-v2&envId=depth-first-search
public class ConvertBstToGreaterTree {
	// Using reverse order traversal
    public TreeNode convertBST(TreeNode root) {
        int[] total = new int[]{0};
        dfs(root, total);
        return root;
    }

    public void dfs(TreeNode root, int[] total){
        if(root == null)
            return;
        
        dfs(root.right, total);

        int tmp = root.val;
        root.val += total[0];
        total[0] += tmp;
        
        dfs(root.left, total);
    }
}
