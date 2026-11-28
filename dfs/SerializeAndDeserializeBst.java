package dfs;

// https://leetcode.com/problems/serialize-and-deserialize-bst/description/?envType=problem-list-v2&envId=depth-first-search
public class SerializeAndDeserializeBst {
	private static final int base = 101;
	private static int idx = 0;

	// Encodes a tree to a single string.
	public String serialize(TreeNode root) {
		// sử dụng mode 101, và kí tự ascii, => với số có 5 kí tự số -> 2 kí tự

		StringBuilder sb = new StringBuilder();
		dfs(root, sb);

		// System.out.println(sb.toString());
		return sb.toString();
	}

	// Decodes your encoded data to tree.
	public TreeNode deserialize(String data) {
		if (data.length() <= 1)
			throw new RuntimeException("Encode data is wrong");

		idx = 0;
		return recover(data, data.length());
	}

	public TreeNode recover(String data, int len) {
		if (idx >= len)
			return null;

		char ch = data.charAt(idx++);
		if ((int) ch == base)
			return null;

		int val = (int) (data.charAt(idx++)) * base + (int) (ch);
		TreeNode root = new TreeNode(val);
		root.left = recover(data, len);
		root.right = recover(data, len);

		return root;
	}

	public void dfs(TreeNode root, StringBuilder sb) {
		if (root == null) {
			sb.append((char) base);
			return;
		}

		int val = root.val;
		// endcode = val % base + val / base
		sb.append((char) (val % base));
		sb.append((char) (val / base));
		dfs(root.left, sb);
		dfs(root.right, sb);
	}
}
