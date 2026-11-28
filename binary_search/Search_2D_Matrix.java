package binary_search;

// https://leetcode.com/problems/search-a-2d-matrix/description/?envType=problem-list-v2&envId=binary-search
public class Search_2D_Matrix {
	public boolean searchMatrix(int[][] matrix, int target) {
		int n = matrix.length;
		int m = matrix[0].length;

		int low = 0;
		int hight = n - 1;

		while (low <= hight) {
			int mid = low + (hight - low) / 2;
			int left = 0;
			int right = m - 1;
			if (target < matrix[mid][left]) {
				hight = mid - 1;
				continue;
			} else if (target > matrix[mid][right]) {
				low = mid + 1;
				continue;
			} else {
				while (left <= right) {
					int col_mid = left + (right - left) / 2;
					if (target == matrix[mid][col_mid]) {
						return true;
					}
					if (target > matrix[mid][col_mid]) {
						left = col_mid + 1;
					} else {
						right = col_mid - 1;
					}
				}
				return false;
			}
		}
		return false;
	}
	
	// hint: coi cả matrix nhu mot day so
	public boolean searchMatrix_better(int[][] matrix, int target) {
	    if (matrix == null || matrix.length == 0 || matrix[0].length == 0)
	        return false;

	    int n = matrix.length;
	    int m = matrix[0].length;

	    int left = 0;
	    int right = n * m - 1;

	    while (left <= right) {
	        int mid = left + (right - left) / 2;

	        int row = mid / m;
	        int col = mid % m;

	        if (matrix[row][col] == target)
	            return true;
	        else if (matrix[row][col] < target)
	            left = mid + 1;
	        else
	            right = mid - 1;
	    }

	    return false;
	}
}
