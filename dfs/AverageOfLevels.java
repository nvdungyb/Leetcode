package pratice.dfs;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class AverageOfLevels {
	public List<Double> averageOfLevels(TreeNode root) {
		Map<Integer, List<Long>> map = new TreeMap<>();
		dfs(root, map, 0);

		List<Double> result = new ArrayList<>();
		for (List<Long> list : map.values()) {
			Double ans = (double) list.stream().reduce(0l, Long::sum) / list.size();
			result.add(ans);
		}

		return result;
	}

	public void dfs(TreeNode node, Map<Integer, List<Long>> map, int level) {
		if (node == null)
			return;

		map.computeIfAbsent(level, k -> new ArrayList<Long>()).add(Long.valueOf(node.val));
		dfs(node.left, map, level + 1);
		dfs(node.right, map, level + 1);
	}
}
