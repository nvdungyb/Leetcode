package pratice.dfs;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

// https://leetcode.com/problems/binary-tree-postorder-traversal/description/
public class PostOrderTraversal {

	// How to do this with Stack.
	public static List<Integer> postorderTraversal(TreeNode root) {
		List<Integer> list = new ArrayList<>();
		if (root == null)
			return list;

		if (root.left != null)
			list.addAll(postorderTraversal(root.left));

		if (root.right != null)
			list.addAll(postorderTraversal(root.right));

		list.add(root.val);
		return list;
	}

	public static List<Integer> postorderTraversalWithStack(TreeNode root) {
		List<Integer> result = new ArrayList<>();
		
		if(root == null)
			return result;

		Stack<TreeNode> st = new Stack<>();
		TreeNode node = root;
		while (node != null || !st.isEmpty()) {
			while(node != null) {
				st.add(node);
				node = node.left;
			}
			
			node = st.pop();
			result.add(node.val);
			node = node.right;
		}

		return result;
	}
}
