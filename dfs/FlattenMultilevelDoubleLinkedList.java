package pratice.dfs;

// https://leetcode.com/problems/flatten-a-multilevel-doubly-linked-list/?envType=problem-list-v2&envId=depth-first-search
public class FlattenMultilevelDoubleLinkedList {
	public Node flatten(Node head) {
		dfs(head);

		return head;
	}

	public Node dfs(Node head) {
		if (head == null || (head.child == null && head.next == null))
			return head;

		if (head.child != null) {
			Node tail = dfs(head.child);
			Node nextNode = head.next;

			// Gán double linkedList
			head.next = head.child;
			head.child.prev = head;

			// Gán double linkedList
			if (nextNode != null) {
				nextNode.prev = tail;
				tail.next = nextNode;
			}

			head.child = null;
		}	

		// todo: xử lý những case thừa dfs. Làm thế nào?
		if (head.next != null) {
			return dfs(head.next);
		}

		return head;
	}

	class Node {
		public int val;
		public Node prev;
		public Node next;
		public Node child;
	};
	
	// code cải tiến
	/*
	 * private Node dfs(Node node) {
    Node current = node;
    Node last = null;

    while (current != null) {
        Node next = current.next;

        // Nếu có child, xử lý child trước
        if (current.child != null) {
            Node childTail = dfs(current.child);

            // Kết nối current <-> child
            current.next = current.child;
            current.child.prev = current;

            // Kết nối childTail <-> next
            if (next != null) {
                childTail.next = next;
                next.prev = childTail;
            }

            // Xóa child
            current.child = null;

            // Đặt current = childTail để tiếp tục sau child
            last = childTail;
            current = next;
        } else {
            last = current;
            current = next;
        }
    }

    return last;
}
	 */
}
