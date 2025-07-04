package pratice.dfs;

public class FlattenBinaryTree {
	
	// Thuật toán: Morris Traversal để duỗi phẳng cây nhị phân
	public void flatten(TreeNode root) {
		TreeNode currNode = root;

		while (currNode != null) {
			if (currNode.left != null) {
				TreeNode predecessor = currNode.left;

				while (predecessor.right != null) {
					predecessor = predecessor.right;
				}

				predecessor.right = currNode.right;
				currNode.right = currNode.left;
				currNode.left = null;
			}

			currNode = currNode.right;
		}
	}
}
