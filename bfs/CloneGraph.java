package bfs;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;

// https://leetcode.com/problems/clone-graph/?envType=problem-list-v2&envId=breadth-first-search
public class CloneGraph {
	class Node {
	    public int val;
	    public List<Node> neighbors;
	    public Node() {
	        val = 0;
	        neighbors = new ArrayList<Node>();
	    }
	    public Node(int _val) {
	        val = _val;
	        neighbors = new ArrayList<Node>();
	    }
	    public Node(int _val, ArrayList<Node> _neighbors) {
	        val = _val;
	        neighbors = _neighbors;
	    }
	}
	
	public Node cloneGraph(Node node) {
        if(node == null)
            return node;

        Node cloned = new Node(node.val);
        Map<Integer, Node> map = new HashMap<>();
        Queue<Node> que = new LinkedList<>();
        que.add(node);
        map.put(node.val, cloned);

        while(!que.isEmpty()){
            Node top = que.poll();

            List<Node> childs = new ArrayList<>();
            for(Node adj : top.neighbors){
                if(!map.containsKey(adj.val)){
                    que.add(adj);
                    map.put(adj.val, new Node(adj.val));
                }
                childs.add(map.get(adj.val));
            }

            map.get(top.val).neighbors = childs;
        }

        return cloned;
	}
}
