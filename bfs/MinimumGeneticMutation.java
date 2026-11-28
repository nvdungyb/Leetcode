package bfs;

import java.util.HashSet;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Set;

// https://leetcode.com/problems/minimum-genetic-mutation/description/?envType=problem-list-v2&envId=breadth-first-search
public class MinimumGeneticMutation {
	public int minMutation(String startGene, String endGene, String[] bank) {
        Set<String> banks = new HashSet<>();
        Set<String> isVisited = new HashSet<>();
        
        banks.add(startGene);
        for(String str : bank){
            banks.add(str);
        }

        if(!banks.contains(endGene))
            return -1;

        Queue<Pair> que = new LinkedList<>();
        que.add(new Pair(endGene, 0));
        isVisited.add(endGene);
        char[] chars = new char[]{'A', 'G', 'C', 'T'};
        while(!que.isEmpty()){
            Pair top = que.poll();
            String gene = top.str;
            int step = top.step;

            if(gene.equals(startGene))
                return step;
            
            StringBuilder sb = new StringBuilder(gene);
            for(int i = 0; i < gene.length(); i++){
                char origin = gene.charAt(i);
                for(char cha : chars){
                    sb.setCharAt(i, cha);
                    String newStr = sb.toString();
                    if(banks.contains(newStr) && !isVisited.contains(newStr)){
                        que.add(new Pair(newStr, step + 1));
                        isVisited.add(newStr);
                    }
                }
                sb.setCharAt(i, origin);
            }
        }

        return -1;
    }


    class Pair{
        String str;
        int step;
        Pair(String str, int step){
            this.str = str;
            this.step = step;
        }
    }
}
