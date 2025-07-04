package pratice.dfs;

// https://leetcode.com/problems/construct-string-from-binary-tree/description/?envType=problem-list-v2&envId=depth-first-search
public class ConstructStringFromBinaryTree {
	public String tree2str(TreeNode t) {
		StringBuilder res = new StringBuilder();
		dfs(t, res);
		return res.toString().substring(1, res.length() - 1);
	}

	public void dfs(TreeNode root, StringBuilder sb) {
		if (root == null)
			return;

		sb.append("(");
		sb.append(root.val);

		if (root.left == null && root.right == null) {
			sb.append(")");
			return;
		}

		if (root.left != null)
			dfs(root.left, sb);
		else {
			sb.append("(");
			sb.append(")");
		}

		dfs(root.right, sb);

		sb.append(")");
	}
	
	// cleaner way
	public static void dfs2(TreeNode t, StringBuilder res) {
        if (t == null)
            return;
        
        res.append(String.valueOf(t.val));
        
        if (t.left == null && t.right == null)
            return;
        
        res.append('(');
        dfs2(t.left, res);
        res.append(')');
        
        if (t.right != null) {
            res.append('(');
            dfs2(t.right, res);
            res.append(')');
        }
    }
}
