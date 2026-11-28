package bfs;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

// https://leetcode.com/problems/numbers-with-same-consecutive-differences/description/?envType=problem-list-v2&envId=breadth-first-search
public class NumbersWithSameConsecDiff {
	public int[] numsSameConsecDiff(int n, int k) {
        Queue<Integer> que = new LinkedList<>();
        for(int i = 1; i <= 9; i++){
            que.add(i);
        }

        List<Integer> result = new ArrayList<>();
        while(!que.isEmpty()){
            int top = que.poll();
            if((int) Math.log10(top) + 1 == n){
                result.add(top);
            }else{
                int lastDigit = top % 10;
                if(lastDigit + k <= 9)
                    que.add(top * 10 + lastDigit + k);
                if(lastDigit - k >= 0 && k != 0)
                    que.add(top * 10 + lastDigit - k);
            }
        }

        int size = result.size();
        int[] res = new int[size];
        for(int i = 0; i < size; i++)
            res[i] = result.get(i);

        return res;
    }
}
