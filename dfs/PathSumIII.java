package pratice.dfs;

import java.util.HashMap;

public class PathSumIII {
	public static int pathSum(TreeNode root, int target) {
		HashMap<Long, Integer> map = new HashMap<>();
		map.put(0l, 1);
		return findPaths(root, target, 0, map);
	}

	private static int findPaths(TreeNode node, int target, long prevSum, HashMap<Long, Integer> map) {
		if (node == null)
			return 0;

		long currSum = prevSum + node.val;
		int path = map.getOrDefault(currSum - target, 0);
		map.put(currSum, map.getOrDefault(currSum, 0) + 1);

		int ans = path + findPaths(node.left, target, currSum, map) + findPaths(node.right, target, currSum, map);
		map.put(currSum, map.get(currSum) - 1);

		return ans;
	}

	public static void main(String[] args) {
		Integer[] arr = new Integer[] { 10, 5, -3, 3, 2, null, 11, 3, -2, null, 1 };

		TreeNode root = BinaryTree.buildTree(arr);
		PreOrderTraversal.pretorderTraversal(root).forEach(val -> System.out.print(val + " -> "));

		int target = 8;
		int totalPath = pathSum(root, target);
		System.out.println("Total path: %d".formatted(totalPath));

	}
}
