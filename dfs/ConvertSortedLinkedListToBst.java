package dfs;

// https://leetcode.com/problems/convert-sorted-list-to-binary-search-tree/

// another sollution for this problem using dfs.
public class ConvertSortedLinkedListToBst {
	public TreeNode sortedListToBST(ListNode head) {
		TreeNode root = convertToBst(head);

		int size = countNodes(root);
		int height = balanceHeight(size);
		int balanceSize = (1 << height) - 1;

		// System.out.println(size + " " + height + " " + balanceSize);

		root = rollLeft(root, size - balanceSize);
		for (int i = balanceSize / 2; i > 0; i /= 2) {
			root = rollLeft(root, i);
		}

		return root;
	}

	private TreeNode rollLeft(TreeNode root, int count) {
		if (root == null || root.right == null || count == 0)
			return root;

		TreeNode newRoot = root.right;
		TreeNode current = root;
		TreeNode previous = null;
		for (int i = 1; i <= count && current != null && current.right != null; i++) {
			TreeNode next = current.right;
			TreeNode nextLeft = next.left;

			// left rotation
			current.right = nextLeft;
			next.left = current;

			if (previous != null)
				previous.right = next;

			previous = next;
			current = next.right;
		}

		return newRoot;
	}

	private TreeNode convertToBst(ListNode head) {
		TreeNode dump = new TreeNode();
		TreeNode curr = dump;
		while (head != null) {
			curr.right = new TreeNode(head.val);
			curr = curr.right;
			head = head.next;
		}
		return dump.right;
	}

	private int countNodes(TreeNode root) {
		int cnt = 0;
		while (root != null) {
			cnt++;
			root = root.right;
		}
		return cnt;
	}

	private int balanceHeight(int size) {
		int ans = 1;
		int h = 0;
		while (ans <= size) {
			ans = ans * 2;
			h++;
		}
		return h - 1;
	}

	public static void main(String[] args) {
		ConvertSortedLinkedListToBst instance = new ConvertSortedLinkedListToBst();

		ListNode n5 = new ListNode(9);
		ListNode n4 = new ListNode(5, n5);
		ListNode n3 = new ListNode(0, n4);
		ListNode n2 = new ListNode(-3, n3);
		ListNode n1 = new ListNode(-10, n2);

		TreeNode root = instance.sortedListToBST(n1);
		inorderTraversal(root);
	}

	private static void inorderTraversal(TreeNode root) {
		// TODO Auto-generated method stub
		if (root == null)
			return;

		inorderTraversal(root.left);
		System.out.println(root.val);
		inorderTraversal(root.right);
	}
}
