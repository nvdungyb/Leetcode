package bfs;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;

import dfs.TreeNode;

// https://leetcode.com/problems/minimum-number-of-operations-to-sort-a-binary-tree-by-level/description/
public class MinimumNumberOfOperationToSortBT {
	public int minimumOperations(TreeNode root) {
		int result = 0;
		Queue<TreeNode> que = new LinkedList<>();
		que.add(root);
		while (!que.isEmpty()) {
			int size = que.size();
			List<Integer> list = new ArrayList<>();
			for (int i = 0; i < size; i++) {
				TreeNode node = que.poll();
				list.add(node.val);

				if (node.left != null)
					que.add(node.left);
				if (node.right != null)
					que.add(node.right);
			}

			result += numSwap(list);
		}

		return result;
	}

	public int numSwap(List<Integer> list) {
		Map<Integer, Integer> originalIdx = new HashMap<>();
		for (int i = 0; i < list.size(); i++) {
			originalIdx.put(list.get(i), i);
		}

		boolean[] isSorted = new boolean[list.size()];
		List<Integer> sortList = new ArrayList<>(list);
		sortList.sort(Integer::compare);

		int res = 0;
		for (int i = 0; i < list.size(); i++) {
			if (!isSorted[i] && list.get(i) != sortList.get(i)) {
				int cnt = 0;
				int j = i;
				while (!isSorted[j]) {
					cnt++;
					isSorted[j] = true;
					j = originalIdx.get(sortList.get(j));
				}

				res += cnt - 1;
			}
		}

		return res;
	}
}
