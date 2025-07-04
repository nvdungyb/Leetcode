package pratice.dfs;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;

public class LevelOrderInNtree {
	public List<List<Integer>> levelOrder(Node root) {
		List<List<Integer>> result = new ArrayList<>();

		if (root == null)
			return result;

		List<Node> que = new LinkedList<>();
		que.add(root);
		result.add(List.of(root.val));

		while (true) {
			List<Node> res = new ArrayList<>();
			while (!que.isEmpty()) {
				Node top = que.removeFirst();
				for (Node node : top.children) {
					res.add(node);
				}
			}

			if (res.size() == 0)
				break;

			result.add(res.stream().map(node -> node.val).collect(Collectors.toList()));
			res.forEach(val -> que.add(val));
		}

		return result;
	}

	private class Node {
		int val;
		List<Node> children;

		@SuppressWarnings("unused")
		Node(int val) {
			this.val = val;
		}

		@SuppressWarnings("unused")
		Node(int val, List<Node> children) {
			this.val = val;
			this.children = children;
		}
	}

	// Using DFS
	public List<List<Integer>> levelOrderDfs(Node root) {
		Map<Integer, List<Integer>> map = new TreeMap<>();

		dfs(root, map, 0);

		return new ArrayList<>(map.values());
	}

	public void dfs(Node root, Map<Integer, List<Integer>> map, int level) {
		if (root == null)
			return;

		map.computeIfAbsent(level, k -> new ArrayList<Integer>()).add(root.val);

		for (Node node : root.children) {
			dfs(node, map, level + 1);
		}
	}
}
