package bfs;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;

// https://leetcode.com/problems/maximize-the-number-of-target-nodes-after-connecting-trees-i/description/?envType=problem-list-v2&envId=breadth-first-search
public class MaximizeTheNumberOfTargetNodes {
	public int[] maxTargetNodes(int[][] edges1, int[][] edges2, int k) {
        //  step 1: find maximum node distance equals k - 1 in the second tree.
        //  step 2: find maxinum node distance equals k in the first tree.
        //  time complexity = O(K * (M + N)).

        Map<Integer, List<Integer>> firstMap = mapToAdj(edges1);
        Map<Integer, List<Integer>> secondMap = mapToAdj(edges2);

        int secondMaxDist = findMaxNodeDistance(secondMap, k - 1);

        int size = firstMap.keySet().size();
        int[] res = new int[size];
        for(int i = 0; i < size; i++){
            int firstMaxDist = bfs(firstMap, new boolean[size], i, k);
            res[i] = firstMaxDist + secondMaxDist;
        }

        return res;
    }

    public int findMaxNodeDistance(Map<Integer, List<Integer>> map, int distance){
        int size = map.keySet().size();
        int res = 0;
        boolean[] isVisited = new boolean[size];
        for(int i = 0; i < size; i++){
        	Arrays.fill(isVisited, false);
            res = Math.max(res, bfs(map, isVisited, i, distance));
        }

        return res;
    }

    public int bfs(Map<Integer, List<Integer>> map, boolean[] isVisited, int u, int distance){
        if(distance < 0)
            return 0;

        Queue<Integer> que = new LinkedList<>();
        que.add(u);
        isVisited[u] = true;
        int cnt = 1;
        while(!que.isEmpty()){
            if(distance == 0)
                return cnt;

            int queSize = que.size();
            for(int i = 0; i < queSize; i++){
                int top = que.poll();
                for(int v : map.getOrDefault(top, List.of())){
                    if(!isVisited[v]){
                        que.add(v);
                        isVisited[v] = true;
                        cnt++;
                    }
                }
            }
            
            distance--;
        }

        return cnt;
    }

    public Map<Integer, List<Integer>> mapToAdj(int[][] edges){
        Map<Integer, List<Integer>> adj = new HashMap<>();
        for(int[] edge : edges){
            adj.computeIfAbsent(edge[0], ls -> new ArrayList<>()).add(edge[1]);
            adj.computeIfAbsent(edge[1], ls -> new ArrayList<>()).add(edge[0]);
        }

        return adj;
    }
}

// Có cách tốt hơn là sử dụng TreeDP: https://chatgpt.com/c/69175c9f-0fb4-8323-b905-3f26fffd9132
