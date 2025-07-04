package pratice;

public class Longest_Panlindrome_Manacher {
	public static String longestPalinDrome(String s) {
		// 1. expanded this string
		StringBuilder sb = new StringBuilder();
		sb.append("#");
		for (int i = 0; i < s.length(); i++) {
			sb.append(s.charAt(i));
			sb.append("#");
		}
		String expandedStr = sb.toString();

		// 2. find lps[]
		int center = 0;
		int right = 0;
		int n = expandedStr.length();
		int[] lps = new int[n];
		for (int i = 0; i < n; i++) {
			int mirror = 2 * center - i;

			if (i < right) {
				// ton tai center
				lps[i] = Math.min(lps[mirror], right - i);
			}

			// Mo rong ve hai phia cua palindrome
			int leftIndex = i - (1 + lps[i]);
			int rightIndex = i + (1 + lps[i]);
			while (leftIndex >= 0 && rightIndex < n
					&& expandedStr.charAt(leftIndex) == expandedStr.charAt(rightIndex)) {
				lps[i]++;
				leftIndex--;
				rightIndex++;
			}

			if (i + lps[i] > right) {
				center = i;
				right = i + lps[i];
			}
		}

		int longestIndex = 0;
		int longest = 0;
		for (int i = 0; i < n; i++) {
			if (lps[i] > longest) {
				longest = lps[i];
				longestIndex = i;
			}
		}

		String res = expandedStr.substring(longestIndex - longest, longestIndex + longest);
		return res.replaceAll(res, "#");
	}

	public static int[] lpsPalinDrome(String s) {
		// 1. expanded this string
		StringBuilder sb = new StringBuilder();
		sb.append("#");
		for (int i = 0; i < s.length(); i++) {
			sb.append(s.charAt(i));
			sb.append("#");
		}
		String expandedStr = sb.toString();

		// 2. find lps[]
		int center = 0;
		int right = 0;
		int n = expandedStr.length();
		int[] lps = new int[n];
		for (int i = 0; i < n; i++) {
			int mirror = 2 * center - i;

			if (i < right) {
				// ton tai center
				lps[i] = Math.min(lps[mirror], right - i);
			}

			// Mo rong ve hai phia cua palindrome
			int leftIndex = i - (1 + lps[i]);
			int rightIndex = i + (1 + lps[i]);
			while (leftIndex >= 0 && rightIndex < n
					&& expandedStr.charAt(leftIndex) == expandedStr.charAt(rightIndex)) {
				lps[i]++;
				leftIndex--;
				rightIndex++;
			}

			if (i + lps[i] > right) {
				center = i;
				right = i + lps[i];
			}
		}

		int longestIndex = 0;
		int longest = 0;
		for (int i = 0; i < n; i++) {
			if (lps[i] > longest) {
				longest = lps[i];
				longestIndex = i;
			}
		}

		return lps;
	}

	public static void main(String[] args) {
		String s = "aaa";
		int ans = 0;
		for (int i = 0; i < s.length(); i++) {
			for (int j = i + 1; j <= s.length(); j++) {
				System.out.println(s.substring(i, j));
			}
		}
	}
}
