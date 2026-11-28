package dfs;

// https://leetcode.com/problems/design-add-and-search-words-data-structure/?envType=problem-list-v2&envId=depth-first-search
public class WordDictionary {
	private Node node;

	public WordDictionary() {
		this.node = new Node();
	}

	public void addWord(String word) {
		Node res = node;
		for (int i = 0; i < word.length(); i++) {
			int idx = word.charAt(i) - 'a';
			if (res.arr[idx] == null)
				res.arr[idx] = new Node();

			res = res.arr[idx];
		}

		res.isWord = true;
	}

	public boolean search(String word) {
		return find(node, word, word.length(), 0);
	}

	private boolean find(Node res, String word, int len, int idx) {
		if (idx == len) {
			return res.isWord;
		}

		char ch = word.charAt(idx);
		if (ch == '.') {
			for (int i = 0; i < 26; i++) {
				if (res.arr[i] != null && find(res.arr[i], word, len, idx + 1))
					return true;
			}
		} else {
			int val = ch - 'a';
			if (res.arr[val] == null)
				return false;
			else
				return find(res.arr[val], word, len, idx + 1);
		}

		return false;
	}

	class Node {
		private Node[] arr = new Node[26];
		private boolean isWord;

		public Node() {
			this.arr = new Node[26];
			this.isWord = false;
		}

		public Node(boolean isWord) {
			this.arr = new Node[26];
			this.isWord = true;
		}
	}
}
