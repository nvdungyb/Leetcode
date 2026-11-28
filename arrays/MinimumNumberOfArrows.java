package arrays;

import java.util.Arrays;

// https://leetcode.com/problems/minimum-number-of-arrows-to-burst-balloons/description/?envType=study-plan-v2&envId=top-interview-150
public class MinimumNumberOfArrows {
	public int findMinArrowShots(int[][] points) {
		// Have better version of this sort. Sort by end instead
		Arrays.sort(points, (int[] a, int[] b) -> {
			int cmp = Integer.compare(a[0], b[0]);
			if (cmp == 0)
				return Integer.compare(a[1], b[1]);
			return cmp;
		});

		int result = 1;
		int idx = 0;
		int size = points.length;
		int end = points[0][1];
		while (idx < size) {
			int firstRange = points[idx][0];
			int secondRange = points[idx][1];
			if (firstRange > end) {
				end = secondRange;
				result++;
			} else {
				end = Integer.min(end, secondRange);
			}

			idx++;
		}

		return result;
	}
}
