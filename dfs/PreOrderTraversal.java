package pratice.dfs;

import java.util.ArrayList;
import java.util.List;

// https://leetcode.com/problems/binary-tree-postorder-traversal/description/
public class PreOrderTraversal {

	// How to do this with Stack.
	public static List<Integer> pretorderTraversal(TreeNode root) {
		List<Integer> list = new ArrayList<>();
		if (root == null)
			return list;

		if (root.left != null)
			list.addAll(pretorderTraversal(root.left));

		list.add(root.val);

		if (root.right != null)
			list.addAll(pretorderTraversal(root.right));

		return list;
	}

//	public static List<Integer> postorderTraversalWithStack(TreeNode root) {
//		List<Integer> result = new ArrayList<>();
//		
//		if(root == null)
//			return result;
//
//		Stack<TreeNode> st = new Stack<>();
//		TreeNode node = root;
//		while (node != null || !st.isEmpty()) {
//			while(node != null) {
//				st.add(node);
//				node = node.left;
//			}
//			
//			node = st.pop();
//			result.add(node.val);
//			node = node.right;
//		}
//
//		return result;
//	}
}
