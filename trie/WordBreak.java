package trie;

import java.util.List;

import trie.Trie.Node;

public class WordBreak {
	public static boolean wordBreak(String s, List<String> wordDict) {
		Trie trie = new Trie();
		for (String str : wordDict)
			trie.insert(str);

		return dfs(trie.root, s);
	}

	public static boolean dfs(Node root, String s) {
		Node node = root;
		for (int i = 0; i < s.length(); i++) {
			int val = s.charAt(i) - 'a';
			if (node.arr[val] != null) {
				if (node.arr[val].isWord) {
					if (dfs(root, s.substring(i + 1)))
						return true;
				}
				node = node.arr[val];
			} else {
				return false;
			}
		}

		return node.isWord;
	}

	public static void main(String[] args) {
		List<String> list = List.of("leet","code");
		String s = "leetcode";
		
		System.out.println(wordBreak(s, list));
	}
}
