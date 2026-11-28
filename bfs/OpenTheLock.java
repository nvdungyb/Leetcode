package bfs;

import java.util.HashSet;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Set;

// https://leetcode.com/problems/open-the-lock/description/?envType=problem-list-v2&envId=breadth-first-search
public class OpenTheLock {
	public int openLock(String[] deadends, String target) {
		Set<String> isVisited = new HashSet<>();
		for (String str : deadends) {
			isVisited.add(str);
		}

		Queue<Pair> que = new LinkedList<>();
		if (!isVisited.contains("0000")) {
			que.add(new Pair("0000", 0));
			isVisited.add("0000");
		}

		while (!que.isEmpty()) {
			Pair top = que.poll();
			String str = top.str;
			int step = top.step;

			if (str.equals(target))
				return step;

			StringBuilder sb = new StringBuilder(str);
			for (int i = 0; i < str.length(); i++) {
				char origin = str.charAt(i);
				int val = Integer.valueOf(String.valueOf(origin));

				String[] newStr = new String[2];
				sb.setCharAt(i, (char) ((val + 1) % 10 + '0'));
				newStr[0] = sb.toString();
				sb.setCharAt(i, (char) ((val - 1 < 0 ? 9 : val - 1) + '0'));
				newStr[1] = sb.toString();

				for (String s : newStr) {
					if (!isVisited.contains(s)) {
						que.add(new Pair(s, step + 1));
						isVisited.add(s);
					}
				}

				sb.setCharAt(i, origin);
			}
		}

		return -1;
	}

	class Pair {
		String str;
		int step;

		Pair(String str, int step) {
			this.str = str;
			this.step = step;
		}
	}
}
