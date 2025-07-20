package pratice.graph;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;

/// https://leetcode.com/problems/get-watched-videos-by-your-friends/description/?envType=problem-list-v2&envId=graph
public class GetWatchedVideos {
	public List<String> watchedVideosByFriends(List<List<String>> watchedVideos, int[][] friends, int id, int level) {
		Map<String, Integer> map = new HashMap<>();
		int n = watchedVideos.size();
		boolean[] isVisited = new boolean[n];
		Queue<Integer> que = new LinkedList<>();
		que.add(id);
		isVisited[id] = true;

		int currLevel = -1;
		while (!que.isEmpty()) {
			int levelSize = que.size();
			currLevel++;
			if (currLevel < level) {
				for (int i = 0; i < levelSize; i++) {
					int top = que.poll();
					for (int val : friends[top]) {
						if (!isVisited[val]) {
							que.add(val);
							isVisited[val] = true;
						}
					}
				}
			} else {
				for (int i = 0; i < levelSize; i++) {
					int top = que.poll();
					for (String val : watchedVideos.get(top)) {
						map.put(val, map.getOrDefault(val, 0) + 1);
					}
				}
			}
		}

		List<String> result = new ArrayList<>(map.keySet());
		result.sort((String a, String b) -> {
			int cmp = Integer.compare(map.get(a), map.get(b));
			if (cmp == 0)
				return a.compareTo(b);
			return cmp;
		});

		return result;
	}
}
