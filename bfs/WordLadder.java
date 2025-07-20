package pratice.bfs;

import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Set;

public class WordLadder {
	class Pair {
		String str;
		int step;

		Pair(String str, int step) {
			this.str = str;
			this.step = step;
		}
	}

	public int ladderLength(String beginWord, String endWord, List<String> wordList) {
		HashMap<String, Boolean> map = new HashMap<>();
		Queue<Pair> que = new LinkedList<>();
		que.add(new Pair(beginWord, 1));
		map.put(beginWord, true);

		while (!que.isEmpty()) {
			Pair top = que.poll();
			if (top.str.equals(endWord))
				return top.step;

			for (String str : wordList) {
				if (!map.getOrDefault(str, false) && differ(top.str, str) == 1) {
					que.add(new Pair(str, top.step + 1));
					map.put(str, true);
				}
			}
		}

		return 0;
	}

	public int differ(String str1, String str2) {
		if (str1.length() > str2.length()) {
			String tmp = str1;
			str1 = str2;
			str2 = tmp;
		}

		int cnt = 0;
		for (int i = 0; i < str1.length(); i++) {
			if (str1.charAt(i) != str2.charAt(i))
				cnt++;
			if (cnt >= 2)
				return 2;
		}

		return cnt;
	}

	// optimized version
	public int ladderLength_Optimized(String beginWord, String endWord, List<String> wordList) {
		Set<String> set = new HashSet<>(wordList);
		Queue<Pair> que = new LinkedList<>();
		que.add(new Pair(beginWord, 1));

		while (!que.isEmpty()) {
			Pair top = que.poll();
			if (top.str.equals(endWord))
				return top.step;

			StringBuilder sb = new StringBuilder(top.str);
			for (int i = 0; i < sb.length(); i++) {
				char org = sb.charAt(i);

				for (char x = 'a'; x <= 'z'; x++) {
					sb.setCharAt(i, x);
					String newString = sb.toString();
					if (!newString.equals(top.str) && set.contains(newString)) {
						que.add(new Pair(newString, top.step + 1));
						set.remove(newString);
					}
				}

				sb.setCharAt(i, org);
			}
		}

		return 0;
	}
}
