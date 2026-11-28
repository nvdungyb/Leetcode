package dfs;

// https://leetcode.com/problems/balance-a-binary-search-tree/description/?envType=problem-list-v2&envId=depth-first-search
public class BalanceBst {
	public TreeNode balanceBST(TreeNode root) {
		root = treeToVine(root);

		int size = countNode(root);
		int balanceHeight = findBalanceHeight(size);
		int balanceSize = (1 << balanceHeight) - 1;

		root = rollLeft(root, size - balanceSize);
		for (int i = balanceSize / 2; i > 0; i /= 2) {
			root = rollLeft(root, i);
		}

		return root;
	}

	private TreeNode rollLeft(TreeNode root, int count) {
		if (root == null || count == 0 || root.right == null)
			return root;

		TreeNode newRoot = root.right;
		TreeNode current = root;
		TreeNode prev = null;
		for (int i = 1; i <= count; i++) {
			TreeNode next = current.right;
			TreeNode nextLeft = next.left;

			current.right = nextLeft;
			next.left = current;

			if (prev != null)
				prev.right = next;

			prev = next;
			current = next.right;
		}

		return newRoot;
	}

	private int findBalanceHeight(int size) {
		int height = 0;
		int ans = 1;
		while (ans <= size + 1) {
			ans = ans * 2;
			height++;
		}

		return height - 1;
	}

	private int countNode(TreeNode root) {
		int cnt = 0;
		while (root != null) {
			root = root.right;
			cnt++;
		}
		return cnt;
	}

	private TreeNode treeToVine(TreeNode root) {
		TreeNode dummy = new TreeNode(0);
		dummy.right = root;
		TreeNode tail = dummy;

		TreeNode current = root;
		while (current != null) {
			if (current.left != null) {
				TreeNode left = current.left;
				current.left = left.right;
				left.right = current;
				current = left;
				tail.right = left;
			} else {
				tail = current;
				current = current.right;
			}
		}

		return dummy.right;
	}
	
	 private TreeNode treeToVine_v2(TreeNode root){
	        if(root == null)
	            return root;

	        TreeNode newRoot = root;
	        TreeNode current = root;
	        TreeNode prev = new TreeNode();
	        boolean isRoot = true;
	        while(current != null && (current.left != null || current.right != null)){
	            if(current.left != null){
	                TreeNode left = current.left;
	                current.left = left.right;
	                left.right = current;
	                current = left;
	                
	                prev.right = left;
	            }else{
	            	 if(isRoot)
	 	                newRoot = current;
	            	 
	            	prev = current;
	                current = current.right;
	                isRoot = false;
	            }
	        }

	        return newRoot;
	    }
	 
	 public static void main(String[] args) {
		BalanceBst instance = new BalanceBst();
		
		TreeNode n4 = new TreeNode(2);
		TreeNode n5 = new TreeNode(13);
		TreeNode n2 = new TreeNode(9, n4, n5);
		TreeNode n3 = new TreeNode(16);
		TreeNode n1 = new TreeNode(14, n2, n3);
		
		TreeNode root = instance.balanceBST(n1);
	}
}
