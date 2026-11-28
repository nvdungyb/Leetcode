package dfs;

// https://leetcode.com/problems/verify-preorder-serialization-of-a-binary-tree/description/
public class IsValidSerializationPreorderBinaryTree {
	public boolean isValidSerialization(String preorder) {
		String[] arr = preorder.split(",");
		int[] idx = new int[] { 0 };
		int len = arr.length;
		boolean ans = serialization(arr, len, idx);
		
		if (idx[0] < len)
			return false;
		
		return ans;
	}

	public boolean serialization(String[] arr, int len, int[] idx) {
		if (idx[0] >= len)
			return false;

		String val = arr[idx[0]++];
		if (val.equals("#")) {
			return true; 			// return null;
		} else {
			String rootVal = val; 	// TreeNode root = new TreeNode(val);
		}

		// root.left = serialization(arr, len, idx);
		if (!serialization(arr, len, idx))
			return false;

		// root.right = serialization(arr, len, idx);
		if (!serialization(arr, len, idx))
			return false;

		return true; 				// return root;
	}
}
