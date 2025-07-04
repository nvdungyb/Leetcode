package pratice.backtracking;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Di_chuyen_trong_me_cung {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		int t = sc.nextInt();

		while (t-- > 0) {
			int n = sc.nextInt();
			int[][] a = new int[n][n];
			init(a, n, sc);

			List<String> result = new ArrayList<>();
			Try(a, 0, 0, "", result);

			if (a[0][0] == 0 && result.size() == 0) {
				System.out.println("-1");
			} else {
				result.sort((String x, String y) -> x.compareTo(y));
				for (String x : result) {
					System.out.println(x);
				}
			}
		}
	}

	private static void Try(int[][] a, int i, int j, String ans, List<String> result) {
		// TODO Auto-generated method stub
		int n = a.length;
		if (i == n - 1 && j == n - 1) {
			result.add(ans);
		}

		if ((i + 1 < n && j < n) && a[i + 1][j] == 1) {
			ans += "D";
			Try(a, i + 1, j, ans, result);
			ans.substring(0, ans.length() - 1);
		}
		
		if ((j + 1 < n && i < n) && a[i][j + 1] == 1) {
			ans += "R";
			Try(a, i, j + 1, ans, result);
			ans.substring(0, ans.length() - 1);
		}
	}

	private static void init(int[][] a, int n, Scanner sc) {
		// TODO Auto-generated method stub
		for (int i = 0; i < n; i++) {
			for (int j = 0; j < n; j++) {
				a[i][j] = sc.nextInt();
			}
		}
	}
}
