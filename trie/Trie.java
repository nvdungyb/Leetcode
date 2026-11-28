package trie;

import java.util.HashSet;
import java.util.Set;

class Trie {
	Node root;
	Set<String> set;

	public Trie() {
		this.root = new Node();
		this.set = new HashSet<>();
	}

	public void insert(String word) {
		Node ans = root;
		for (int i = 0; i < word.length(); i++) {
			int val = word.charAt(i) - 'a';
			if (ans.arr[val] == null) {
				ans.arr[val] = new Node();
			}
			ans = ans.arr[val];
		}

		this.set.add(word);
		ans.isWord = true;
	}

	public boolean search(String word) {
		Node ans = root;
		for (int i = 0; i < word.length(); i++) {
			int val = word.charAt(i) - 'a';
			if (ans.arr[val] == null) {
				return false;
			}
			ans = ans.arr[val];
		}
		return ans.isWord;
	}

	public boolean startsWith(String prefix) {
		Node ans = root;
		for (int i = 0; i < prefix.length(); i++) {
			int val = prefix.charAt(i) - 'a';
			if (ans.arr[val] == null) {
				return false;
			}
			ans = ans.arr[val];
		}

		return true;
	}

	public class Node {
		static final int size = 'z' - 'a' + 1;
		Node[] arr;
		boolean isWord;

		public Node() {
			this.arr = new Node[size];
			this.isWord = false;
		}

		public Node(boolean isWord) {
			this.arr = new Node[size];
			this.isWord = isWord;
		}
	}
}