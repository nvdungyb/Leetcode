package bfs;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;

// https://leetcode.com/problems/time-needed-to-inform-all-employees/description/?envType=problem-list-v2&envId=breadth-first-search
public class InformAllEmployee {
	public int numOfMinutes(int n, int headID, int[] manager, int[] informTime) {
		Map<Integer, List<Integer>> map = new HashMap<>();
		for (int i = 0; i < n; i++) {
			if (i != headID)
				map.computeIfAbsent(manager[i], employeeList -> new ArrayList<>()).add(i);
		}

		int result = 0;
		Queue<Pair> que = new LinkedList<>();
		que.add(new Pair(headID, informTime[headID]));
		while (!que.isEmpty()) {
			Pair top = que.poll();
			List<Integer> list = map.getOrDefault(top.emp, List.of());
			for (int emp : list) {
				result = Integer.max(result, top.informTime + informTime[emp]);
				que.add(new Pair(emp, top.informTime + informTime[emp]));
			}
		}

		return result;
	}

	class Pair {
		int emp, informTime;

		Pair(int emp, int inform) {
			this.emp = emp;
			this.informTime = inform;
		}
	}
}
