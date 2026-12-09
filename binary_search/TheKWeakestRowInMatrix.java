package binary_search;

import java.util.Comparator;
import java.util.PriorityQueue;

// https://leetcode.com/problems/the-k-weakest-rows-in-a-matrix/description/?envType=problem-list-v2&envId=binary-search
public class TheKWeakestRowInMatrix {
    public int[] kWeakestRows(int[][] mat, int k) {
        Comparator<int[]> comparator = 
        Comparator.comparingInt((int[] a) -> a[0])
                        .thenComparing(a -> a[1]);

        PriorityQueue<int[]> min_heap = new PriorityQueue<>(comparator);
        
        int n = mat.length;
        int m = mat[0].length;
        for(int i = 0; i < n; i++){
            int soldiers = findSoldiers(mat, i, 0, m - 1);
            min_heap.add(new int[]{soldiers, i});
        }

        int[] res = new int[k];
        for(int i = 0; i < k; i++){
            int[] top = min_heap.poll();
            res[i] = top[1];
        }

        return res;
    }

    private int findSoldiers(int[][] mat, int row, int left, int right){
        if(left > right)
            return left;

        int mid = left + (right - left) / 2;

        if(mat[row][mid] == 1){
            return findSoldiers(mat, row, mid + 1, right);
        }else{
            return findSoldiers(mat, row, left, mid - 1);
        }
    }
}
