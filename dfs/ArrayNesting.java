package pratice.dfs;

public class ArrayNesting {
	public int arrayNesting(int[] nums) {
		int size = nums.length;
		boolean[] isVisited = new boolean[size];

		int[] result = new int[] { 0 };
		for (int i = 0; i < size; i++) {
			if (!isVisited[i])
				dfs(nums, result, isVisited, i, 1);
		}

		return result[0];
	}

	public void dfs(int[] nums, int[] result, boolean[] isVisited, int index, int step) {
		isVisited[index] = true;
		
		int nextIndex = nums[index];
		if (isVisited[nextIndex] == true) {
			result[0] = Math.max(result[0], step);
		} else {
			dfs(nums, result, isVisited, nextIndex, step + 1);
		}
	}
}
