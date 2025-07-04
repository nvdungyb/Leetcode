package pratice.sliding_window;

public class Number_of_substrings {

	public static int numberOfSubstrings(String str) {
		int[] count = new int[3]; // Đếm a, b, c
		int result = 0;
		int left = 0;

		for (int right = 0; right < str.length(); right++) {
			count[str.charAt(right) - 'a']++;

			while (count[0] > 0 && count[1] > 0 && count[2] > 0) {
				result += str.length() - right;
				count[str.charAt(left) - 'a']--;
				left++;
			}
		}

		return result;
	}

	public static void main(String[] args) {
		String s = "aaacb";
		System.out.println("Number of substring containing all three characters : " + numberOfSubstrings(s));
	}
}
