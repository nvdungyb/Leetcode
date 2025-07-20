package pratice.bfs;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

// https://leetcode.com/problems/word-ladder-ii/description/?envType=problem-list-v2&envId=breadth-first-search
public class WordLadder_II {
	public List<List<String>> findLadders(String beginWord, String endWord, List<String> wordList) {
		List<List<String>> result = new ArrayList<>();
		Set<String> dict = new HashSet<>(wordList);

		if (!dict.contains(endWord))
			return result;

		// Map dùng để lưu các từ cha của mỗi từ
		Map<String, List<String>> parents = new HashMap<>();

		// Duyệt BFS
		Queue<String> queue = new LinkedList<>();
		queue.offer(beginWord);

		Set<String> visited = new HashSet<>();
		visited.add(beginWord);

		boolean found = false;

		while (!queue.isEmpty() && !found) {
			Set<String> currentLevelVisited = new HashSet<>();
			int size = queue.size();

			for (int i = 0; i < size; i++) {
				String word = queue.poll();
				char[] chs = word.toCharArray();

				for (int j = 0; j < chs.length; j++) {
					char original = chs[j];
					for (char c = 'a'; c <= 'z'; c++) {
						if (c == original)
							continue;
						chs[j] = c;
						String newWord = new String(chs);

						if (!dict.contains(newWord))
							continue;

						// Chỉ xử lý nếu chưa thăm ở tầng trước
						if (!visited.contains(newWord)) {
							// Nếu là lần đầu gặp ở tầng này, thêm vào hàng đợi
							if (!currentLevelVisited.contains(newWord)) {
								queue.offer(newWord);
								currentLevelVisited.add(newWord);
								parents.put(newWord, new ArrayList<>());
							}
							// Thêm cha của newWord
							parents.get(newWord).add(word);

							// Nếu đã đến endWord, đánh dấu để dừng
							if (newWord.equals(endWord)) {
								found = true;
							}
						}
					}
					chs[j] = original; // khôi phục ký tự
				}
			}

			visited.addAll(currentLevelVisited);
		}

		// Nếu tìm được đường đi tới endWord thì dựng kết quả
		if (found) {
			List<String> path = new ArrayList<>();
			backtrack(result, path, endWord, beginWord, parents);
		}

		return result;
	}

	// Dựng lại đường đi từ endWord về beginWord
	private void backtrack(List<List<String>> result, List<String> path, String word, String beginWord,
			Map<String, List<String>> parents) {
		if (word.equals(beginWord)) {
			path.add(word);
			List<String> temp = new ArrayList<>(path);
			Collections.reverse(temp);
			result.add(temp);
			path.remove(path.size() - 1);
			return;
		}

		path.add(word);
		if (parents.containsKey(word)) {
			for (String p : parents.get(word)) {
				backtrack(result, path, p, beginWord, parents);
			}
		}
		path.remove(path.size() - 1);
	}

}
