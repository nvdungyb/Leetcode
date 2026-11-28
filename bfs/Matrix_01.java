package bfs;

import java.util.LinkedList;
import java.util.Queue;

// https://leetcode.com/problems/01-matrix/description/
public class Matrix_01 {
	public int[][] updateMatrix(int[][] mat) {
        int n = mat.length;
        int m = mat[0].length;

        int[][] result = new int[n][m];
        boolean[][] isVisited = new boolean[n][m];
        int[][] step = new int[][]{{1,0},{0,1},{0,-1},{-1,0}};
        Queue<int[]> que = new LinkedList<>();
        for(int i = 0; i < n; i++){
            for(int j = 0; j < m; j++){
                if(mat[i][j] == 0){
                    que.add(new int[]{i,j});
                    isVisited[i][j] = true;
                }
            }
        }

        while(!que.isEmpty()){
            int[] top = que.poll();
            for(int [] st : step){
                int x = top[0] + st[0];
                int y = top[1] + st[1];
                if(x >= 0 && x < n && y >= 0 && y < m && mat[x][y] == 1 && !isVisited[x][y]){
                    que.add(new int[]{x,y});
                    result[x][y] = result[top[0]][top[1]] + 1;
                    isVisited[x][y] = true;
                }
            }
        }

        return result;
    }
}
