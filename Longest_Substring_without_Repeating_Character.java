package pratice;

import java.util.HashMap;
import java.util.Map;

public class Longest_Substring_without_Repeating_Character {
	public static int lengthOfLongestSubstring(String s) {
		int firstIdx = 0;
		int result = 0;

		int n = s.length();
		Map<Character, Boolean> map = new HashMap<>();
		for (int i = 0; i < n; i++) {
			char ch = s.charAt(i);

			boolean isExisted = map.getOrDefault(ch, false);
			if (isExisted) {
				while (firstIdx < i) {
					char tmp = s.charAt(firstIdx);
					map.put(tmp, false);
					firstIdx++;

					if (tmp == ch)
						break;
				}
			}

			map.put(ch, true);
			result = Math.max(result, i - firstIdx + 1);
		}
		return result;
	}

	public static void main(String[] args) {
		String s = "dvdf";

		System.out.println(lengthOfLongestSubstring(s));
	}
}
