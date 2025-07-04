package pratice.dfs;

public class FloodFill {
	public int[][] floodFill(int[][] image, int sr, int sc, int color) {
		int n = image.length;
		int m = image[0].length;
		boolean[][] isVisited = new boolean[n][m];
		int[][] step = new int[][] { { 0, 1 }, { 1, 0 }, { -1, 0 }, { 0, -1 } };

		dfs(image, isVisited, step, sr, sc, color);

		return image;
	}

	public void dfs(int[][] image, boolean[][] isVisited, int[][] step, int x, int y, int color) {
		int n = image.length;
		int m = image[0].length;

		isVisited[x][y] = true;
		for (int i = 0; i < step.length; i++) {
			int x_new = x + step[i][0];
			int y_new = y + step[i][1];

			if (x_new >= 0 && x_new < n && y_new >= 0 && y_new < m && !isVisited[x_new][y_new]
					&& image[x][y] == image[x_new][y_new]) {
				dfs(image, isVisited, step, x_new, y_new, color);
			}
		}

		image[x][y] = color;
	}
}
