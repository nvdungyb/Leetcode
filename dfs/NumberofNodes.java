package dfs;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// https://leetcode.com/problems/number-of-nodes-in-the-sub-tree-with-the-same-label/description/?envType=problem-list-v2&envId=breadth-first-search
public class NumberofNodes {
	public int[] countSubTrees(int n, int[][] edges, String labels) {
        Map<Integer, List<Integer>> adj = new HashMap<>();
        for(int[] edge : edges){
            int u = edge[0];
            int v = edge[1];
            adj.computeIfAbsent(u, k -> new ArrayList<>()).add(v);
            adj.computeIfAbsent(v, k -> new ArrayList<>()).add(u);
        }

        boolean[] isVisited = new boolean[n];
        int[] ans = new int[n];
        dfs(adj, ans, isVisited, labels, 0);
        return ans;
    }

    public int[] dfs(Map<Integer, List<Integer>> adj, int[]ans, boolean[] isVisited, String labels, int u){
        isVisited[u] = true;
        int[] res = new int[26];
        for(int v : adj.getOrDefault(u, List.of())){
            if(!isVisited[v]){
                int[] child = dfs(adj, ans, isVisited, labels, v);
                for(int i = 0; i < 26; i++){
                    res[i] += child[i];
                }
            }
        }

        int currIdx = labels.charAt(u) - 'a';
        res[currIdx]++;
        ans[u] = res[currIdx];
        return res;
    }
}

// todo: thử dfs không dequy xem sao?
