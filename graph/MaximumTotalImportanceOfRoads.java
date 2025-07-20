package pratice.graph;

import java.util.ArrayList;
import java.util.List;

// https://leetcode.com/problems/maximum-total-importance-of-roads/?envType=problem-list-v2&envId=graph
@SuppressWarnings("unused")
public class MaximumTotalImportanceOfRoads {
	public static long maximumImportance(int n, int[][] roads) {
		int[] degree = new int[n + 1];
		for (int[] road : roads) {
			degree[road[0]]++;
			degree[road[1]]++;
		}

		int[] values = new int[n];
		int value = n;

//		List<Integer> indices = new ArrayList<>();
		int[] indices = new int[n];
		for (int i = 0; i < n; i++) {
			indices[i] = i;
		}

//		indices.sort((a, b) -> Integer.compare(degree[b], degree[a]));
		customSort(indices, degree);

		for (int index : indices) {
			values[index] = value--;
		}

		long result = findResult(roads, n, values);
		return result;
	}

	private static void customSort(int[] arr, int[] degree) {
		int n = arr.length;
		for (int i = 0; i < n; i++) {
			int max = i;
			for (int j = i; j < n; j++) {
				if (degree[arr[max]] < degree[arr[j]])
					max = j;
			}

			int tmp = arr[i];
			arr[i] = arr[max];
			arr[max] = tmp;
		}
	}

	public static long findResult(int[][] roads, int n, int[] values) {
		long result = 0;
		for (int[] road : roads) {
			result += (values[road[0]] + values[road[1]]);
		}

		return result;
	}

	public static void main(String[] args) {
		int n = 5;
		int[][] roads = new int[][] { { 0, 1 }, { 1, 2 }, { 2, 3 }, { 0, 2 }, { 1, 3 }, { 2, 4 } };

		long result = maximumImportance(n, roads);
		System.out.println(result);
	}
}
