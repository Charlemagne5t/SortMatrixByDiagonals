import java.util.*;
class Solution {
    public int[][] sortMatrix(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        for(int i = 0; i < m; i++) {
            int y = i;
            int x = 0;
            List<Integer> d = new ArrayList<>();
            while(y < m && x < n){
                d.add(grid[y][x]);
                y++;
                x++;
            }
            Collections.sort(d, Comparator.reverseOrder());
            
            y = i;
            x = 0;
            int k = 0;
            while(y < m && x < n){
                grid[y][x] = d.get(k);
                k++;
                y++;
                x++;
            }
           
        }
        for(int j = 1; j < n; j++){
            int x = j;
            int y = 0;
            List<Integer> d = new ArrayList<>();
            while(y < m && x < n){
                d.add(grid[y][x]);
                y++;
                x++;
            }
            Collections.sort(d);

            y = 0;
            x = j;
            int k = 0;
            while(y < m && x < n){
                grid[y][x] = d.get(k);
                k++;
                y++;
                x++;
            }

        }
        
        return grid;
    }
}