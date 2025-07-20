package pratice.bfs;

import java.util.LinkedList;
import java.util.Queue;

public class SumOfNodesWithEvenValuedGrandParent {
	public class TreeNode {
		int val;
		TreeNode left;
		TreeNode right;

		TreeNode() {
		}

		TreeNode(int val) {
			this.val = val;
		}

		TreeNode(int val, TreeNode left, TreeNode right) {
			this.val = val;
			this.left = left;
			this.right = right;
		}
	}

	class Node {
		int parent;
		TreeNode root;

		Node(TreeNode root, int parent) {
			this.root = root;
			this.parent = parent;
		}
	}

	public int sumEvenGrandparent(TreeNode root) {
		int result = 0;
		Queue<Node> que = new LinkedList<>();
		que.add(new Node(root, -1));

		while (!que.isEmpty()) {
			Node top = que.poll();

			TreeNode treeNode = top.root;
			if (treeNode.left != null) {
				if (top.parent % 2 == 0)
					result += treeNode.left.val;

				que.add(new Node(treeNode.left, treeNode.val));
			}

			if (treeNode.right != null) {
				if (top.parent % 2 == 0)
					result += treeNode.right.val;

				que.add(new Node(treeNode.right, treeNode.val));
			}
		}

		return result;
	}
}
