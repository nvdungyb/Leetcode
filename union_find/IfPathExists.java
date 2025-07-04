package pratice.union_find;

// https://leetcode.com/problems/find-if-path-exists-in-graph/description/?envType=problem-list-v2&envId=union-find
public class IfPathExists {
	public boolean validPath(int n, int[][] edges, int source, int destination) {
		int[] nums = new int[n + 5];
		int[] parent = new int[n + 5];
		init(nums, parent, n);

		for (int i = 0; i < edges.length; i++) {
			int head = edges[i][0];
			int tail = edges[i][1];

			union(head, tail, parent, nums);
		}

		return isValidPath(parent, source, destination);
	}

	public boolean isValidPath(int[] parent, int source, int destination) {
		int a = findParent(source, parent);
		int b = findParent(destination, parent);
		return a == b;
	}

	public void union(int head, int tail, int[] parent, int[] nums) {
		int a = findParent(head, parent);
		int b = findParent(tail, parent);

		if (a != b) {
			if (nums[a] < nums[b]) {
				int tmp = a;
				a = b;
				b = tmp;
			}

			nums[a] += nums[b];
			parent[b] = a;
		}
	}

	public int findParent(int u, int[] parent) {
		if (u != parent[u]) {
			parent[u] = findParent(parent[u], parent);
		}

		return parent[u];
	}

	public void init(int[] nums, int[] parent, int n) {
		for (int i = 0; i < n; i++) {
			nums[i] = 1;
			parent[i] = i;
		}
	}
}
