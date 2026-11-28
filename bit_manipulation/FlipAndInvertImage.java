package bit_manipulation;

// https://leetcode.com/problems/flipping-an-image/description/?envType=problem-list-v2&envId=bit-manipulation
public class FlipAndInvertImage {
	public int[][] flipAndInvertImage(int[][] image) {
		int n = image.length;
		int[][] result = new int[n][n];

		for (int i = 0; i < n; i++) {
			for (int j = 0; j < n; j++) {
				result[i][n - j - 1] = (image[i][j] ^ 1);
			}
		}

		return result;
	}
}
