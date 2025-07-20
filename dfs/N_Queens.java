package pratice.dfs;

import java.util.ArrayList;
import java.util.List;

public class N_Queens {
	public List<List<String>> solveNQueens(int n) {
		List<List<String>> result = new ArrayList<>();

		boolean[] nguoc = new boolean[2 * n + 1];
		boolean[] xuoi = new boolean[2 * n + 1];
		boolean[] cot = new boolean[n + 1];
		boolean[][] isVisited = new boolean[n + 1][n + 1];
		dfs(nguoc, xuoi, cot, isVisited, 1, n, result);

		return result;
	}

	public void dfs(boolean[] nguoc, boolean[] xuoi, boolean[] cot, boolean[][] isVisited, int i, int n,
			List<List<String>> result) {
		if (i == n + 1) {
			List<String> list = new ArrayList<>();
			for (int ix = 1; ix <= n; ix++) {
				StringBuilder sb = new StringBuilder();
				for (int j = 1; j <= n; j++) {
					if (isVisited[ix][j])
						sb.append("Q");
					else
						sb.append(".");
				}

				list.add(sb.toString());
			}

			result.add(list);
		} else {
			for (int j = 1; j <= n; j++) {
				if (!nguoc[i - j + n] && !xuoi[i + j - 1] && !cot[j]) {
					nguoc[i - j + n] = true;
					xuoi[i + j - 1] = true;
					cot[j] = true;
					isVisited[i][j] = true;

					dfs(nguoc, xuoi, cot, isVisited, i + 1, n, result);

					nguoc[i - j + n] = false;
					xuoi[i + j - 1] = false;
					cot[j] = false;
					isVisited[i][j] = false;
				}
			}
		}
	}
}
