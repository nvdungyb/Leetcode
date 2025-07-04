package pratice.bfs;

import java.util.LinkedList;
import java.util.Queue;

public class NextRightPointer {
	
	// O(N) time sv O(N) space complexity
	public Node connect(Node root) {
        if(root == null)
            return null;
    
        Queue<Node> que = new LinkedList<>();
        que.add(root);

        while(!que.isEmpty()){
            int size = que.size();
            Node prev = null;
            for(int i = 0; i < size; i++){
                Node node = que.poll();
                
                if(node.left != null)
                    que.add(node.left);
                if(node.right != null)
                    que.add(node.right);

                if(prev != null)
                    prev.next = node;
                
                prev = node;
            }
            prev.next = null;
        }

        return root;
    }
	
	// Very clever
	// O(N) time sv O(1) space complexity
	public Node connectV2(Node root) {
        if(root == null)
            return null;
    
        Node center = root;
        Node leftMost = root.left;
        
        while(leftMost != null) {
        	leftMost.next = center.right;
        	
        	while(center.next != null) {
        		center.right.next = center.next.left;
        		center.next.left.next = center.next.right;
        		center = center.next;
        	}
        	center.next = null;
        	
        	center = leftMost;
        	leftMost = center.left;
        }
        
        return root;
    }
	
	class Node {
	    public int val;
	    public Node left;
	    public Node right;
	    public Node next;

	    public Node() {}
	    
	    public Node(int _val) {
	        val = _val;
	    }

	    public Node(int _val, Node _left, Node _right, Node _next) {
	        val = _val;
	        left = _left;
	        right = _right;
	        next = _next;
	    }
	};
}
