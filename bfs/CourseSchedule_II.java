package pratice.bfs;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;

public class CourseSchedule_II {
	//	Kahn's algorithm
	public int[] findOrder(int numCourses, int[][] prerequisites) {
		Map<Integer, List<Integer>> map = new HashMap<>();
		int[] inDegree = new int[numCourses];
		for (int[] arr : prerequisites) {
			map.computeIfAbsent(arr[1], t -> new ArrayList<Integer>()).add(arr[0]);
			inDegree[arr[0]]++;
		}

		Queue<Integer> que = new LinkedList<>();
		for (int i = 0; i < numCourses; i++) {
			if (inDegree[i] == 0)
				que.add(i);
		}

		int[] result = new int[numCourses];
		int index = 0;
		while (!que.isEmpty()) {
			int top = que.poll();
			result[index++] = top;

			for (int u : map.getOrDefault(top, List.of())) {
				inDegree[u]--;
				if (inDegree[u] == 0)
					que.add(u);
			}
		}

		return index != numCourses ? new int[0] : result;
	}
}
