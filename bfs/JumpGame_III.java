package bfs;

import java.util.LinkedList;
import java.util.Queue;

// https://leetcode.com/problems/jump-game-iii/?envType=problem-list-v2&envId=breadth-first-search
public class JumpGame_III {
	public boolean canReach(int[] arr, int start) {
        int size = arr.length;
        if(start >= size || start < 0)
            return false;

        boolean[] isVisited = new boolean[size];
        Queue<Integer> que = new LinkedList<>();
        que.add(start);
        isVisited[start] = true;
        while(!que.isEmpty()){
            int top = que.poll();
            if(arr[top] == 0)
                return true;

            int nextIdx = top + arr[top];
            int prevIdx = top - arr[top];
            if(nextIdx < size && !isVisited[nextIdx]){
                que.add(nextIdx);
                isVisited[nextIdx] = true;
            }
            if(prevIdx >= 0 && !isVisited[prevIdx]){
                que.add(prevIdx);
                isVisited[prevIdx] = true;
            }
        }

        return false;
    } 
}
