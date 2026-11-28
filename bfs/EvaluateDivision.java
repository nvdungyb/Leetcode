package bfs;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

// https://leetcode.com/problems/evaluate-division/description/?envType=problem-list-v2&envId=breadth-first-search
public class EvaluateDivision {
	public double[] calcEquation(List<List<String>> equations, double[] values, List<List<String>> queries) {
		Map<String, List<Pair>> map = new HashMap<>();
		int size = equations.size();
		for (int i = 0; i < size; i++) {
			List<String> equation = equations.get(i);
			String first = equation.get(0);
			String second = equation.get(1);
			double value = values[i];

			map.computeIfAbsent(first, val -> new ArrayList<>()).add(new Pair(second, value));
			map.computeIfAbsent(second, val -> new ArrayList<>()).add(new Pair(first, (1.0 / value)));
		}

		int querySize = queries.size();
		double[] result = new double[querySize];
		for (int i = 0; i < querySize; i++) {
			List<String> query = queries.get(i);
			String first = query.get(0);
			String second = query.get(1);

			double res = findResult(map, first, second);
			result[i] = res;
		}

		return result;
	}

	public double findResult(Map<String, List<Pair>> map, String first, String second) {
		double ans = 1.0;
		Set<String> isVisited = new HashSet<>();
		Queue<Pair> que = new LinkedList<>();
		que.add(new Pair(first, ans));
		while (!que.isEmpty()) {
			Pair top = que.poll();
			if (top.division.equals(second) && map.containsKey(second))
				return top.value;

			List<Pair> list = map.getOrDefault(top.division, List.of());
			for (Pair pair : list) {
				if (!isVisited.contains(pair.division)) {
					que.add(new Pair(pair.division, top.value * pair.value));
					isVisited.add(pair.division);
				}
			}
		}

		return -1.0;
	}

	class Pair {
		String division;
		double value;

		Pair(String division, double value) {
			this.division = division;
			this.value = value;
		}
	}
}
