package pratice.dfs;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CourseSchedule_I {
	public boolean canFinish(int numCourses, int[][] prerequisites) {
		Map<Integer, List<Integer>> map = new HashMap<>();
		for (int[] arr : prerequisites) {
			map.computeIfAbsent(arr[0], t -> new ArrayList<Integer>()).add(arr[1]);
		}

		int[] status = new int[numCourses];

		return resolve(map, status);
	}

	public boolean resolve(Map<Integer, List<Integer>> map, int[] status) {
		for (int key : map.keySet()) {
			if (!dfs(key, map, status)) {
				return false;
			}
		}
		return true;
	}

	public boolean dfs(int u, Map<Integer, List<Integer>> map, int[] status) {
		status[u] = 1;
		for (int v : map.getOrDefault(u, List.of())) {
			if (status[v] != 2) {
				if (status[v] == 1) {
					return false;
				}

				if (!dfs(v, map, status)) {
					return false;
				}
			}
		}
		status[u] = 2;

		return true;
	}
}
