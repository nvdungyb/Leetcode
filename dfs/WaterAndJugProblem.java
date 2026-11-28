package dfs;

// https://leetcode.com/problems/water-and-jug-problem/description/?envType=problem-list-v2&envId=depth-first-search
public class WaterAndJugProblem {
	// if: ax + by == target <=> target % ucln(x, y) == 0
	public boolean canMeasureWater(int x, int y, int target) {
		if (target <= x + y && target % ucln(x, y) == 0)
			return true;
		return false;
	}

	public int ucln(int a, int b) {
		if (b == 0)
			return a;
		return ucln(b, a % b);
	}
}
