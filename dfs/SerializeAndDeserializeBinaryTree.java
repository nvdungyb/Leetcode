package dfs;

// https://leetcode.com/problems/serialize-and-deserialize-binary-tree/
public class SerializeAndDeserializeBinaryTree {
	private static int base = 1000;
	private static int divisor = 101;
	private static int idx = 0;

	// Encodes a tree to a single string.
	public String serialize(TreeNode root) {
		StringBuilder sb = new StringBuilder();
		dfs(root, sb);
		return sb.toString();
	}

	// Decodes your encoded data to tree.
	public TreeNode deserialize(String data) {
		idx = 0;
		return resolve(data, data.length());
	}

	public TreeNode resolve(String data, int len) {
		if (idx >= len)
			return null;

		char ch = data.charAt(idx++);
		if (ch == '0')
			return null;

		int val = (int) (ch) * divisor + (int) (data.charAt(idx++)) - base;
		TreeNode root = new TreeNode(val);
		root.left = resolve(data, len);
		root.right = resolve(data, len);

		return root;
	}

	public void dfs(TreeNode root, StringBuilder sb) {
		if (root == null) {
			sb.append(0);
			return;
		}

		int val = root.val + base;
		sb.append((char) (val / divisor));
		sb.append((char) (val % divisor));
		dfs(root.left, sb);
		dfs(root.right, sb);
	}
}
