package arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

// https://leetcode.com/problems/merge-intervals/description/?envType=study-plan-v2&envId=top-interview-150
public class MergeIntervals {
	public int[][] merge(int[][] arr) {
        Arrays.sort(arr, (a, b) -> {
            int cmp = Integer.compare(a[0], b[0]);
            if(cmp == 0)
                return Integer.compare(a[1], b[1]);
            return cmp;
        });

        int idx = 0;
        int start = arr[0][0];
        int end = arr[0][1];
        List<int[]> res = new ArrayList<>();
        while(idx < arr.length){
            if(arr[idx][0] <= end){
                end = Math.max(arr[idx][1], end);
            }else if(arr[idx][0] > end){
                res.add(new int[]{start, end});
                start = arr[idx][0];
                end = arr[idx][1];
            }
            idx++;
        }
        res.add(new int[]{start, end});

       return res.toArray(new int[res.size()][]);
    }   
}
