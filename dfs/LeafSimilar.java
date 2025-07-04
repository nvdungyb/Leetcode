package pratice.dfs;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class LeafSimilar {
	public boolean leafSimilar(TreeNode root1, TreeNode root2) {
		List<Integer> leafRoot1 = new ArrayList<>();
		dfs(root1, leafRoot1);

		List<Integer> leafRoot2 = new ArrayList<>();
		dfs(root2, leafRoot2);

		return leafRoot1.equals(leafRoot2);
	}

	public void dfs(TreeNode root, List<Integer> leafNodes) {
		if (root == null)
			return;
		if (isLeaf(root))
			leafNodes.add(root.val);

		dfs(root.left, leafNodes);
		dfs(root.right, leafNodes);
	}

	public boolean isLeaf(TreeNode node) {
		return node.left == null && node.right == null;
	}

	// optimal way
	public boolean leafSimilarOptimal(TreeNode root1, TreeNode root2) {
		Stack<TreeNode> s1 = new Stack<>(), s2 = new Stack<>();
		s1.push(root1);
		s2.push(root2);
		while (!s1.empty() && !s2.empty())
			if (dfs(s1) != dfs(s2))
				return false;
		return s1.empty() && s2.empty();
	}

	public int dfs(Stack<TreeNode> s) {
		while (true) {
			TreeNode node = s.pop();
			if (node.right != null)
				s.push(node.right);
			if (node.left != null)
				s.push(node.left);
			if (node.left == null && node.right == null)
				return node.val;
		}
	}
}
